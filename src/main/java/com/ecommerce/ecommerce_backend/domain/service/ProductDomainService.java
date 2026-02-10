package com.ecommerce.ecommerce_backend.domain.service;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.domain.model.product.ProductStatus;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;

public class ProductDomainService {
    
    public BigDecimal calculateDiscountedPrice(Product product, BigDecimal discountPercentage) {
        Objects.requireNonNull(product, "Product cannot be null");
        Objects.requireNonNull(discountPercentage, "Discount percentage cannot be null");
        
        if (discountPercentage.compareTo(BigDecimal.ZERO) < 0 || 
            discountPercentage.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Discount percentage must be between 0 and 100");
        }
        
        BigDecimal originalPrice = product.getPrice();
        BigDecimal discount = originalPrice
            .multiply(discountPercentage)
            .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
        
        return originalPrice.subtract(discount);
    }
    
    public boolean canFulfillOrder(Product product, int requestedQuantity) {
        Objects.requireNonNull(product, "Product cannot be null");
        
        if (requestedQuantity <= 0) {
            return false;
        }
        
        if (!product.isAvailable()) {
            return false;
        }
        
        return product.hasStock(requestedQuantity);
    }
    
    public BigDecimal calculateAveragePrice(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal sum = products.stream()
            .map(Product::getPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        return sum.divide(
            BigDecimal.valueOf(products.size()), 
            2, 
            RoundingMode.HALF_UP
        );
    }
    
    public boolean needsReorder(Product product, int reorderLevel) {
        Objects.requireNonNull(product, "Product cannot be null");
        
        if (reorderLevel < 0) {
            throw new IllegalArgumentException("Reorder level cannot be negative");
        }
        
        if (product.getStatus() == ProductStatus.DISCONTINUED) {
            return false;
        }
        
        return product.getStockQuantity() <= reorderLevel;
    }
    
    public BigDecimal calculateInventoryValue(Product product) {
        Objects.requireNonNull(product, "Product cannot be null");
        
        return product.getPrice()
            .multiply(BigDecimal.valueOf(product.getStockQuantity()));
    }
    
    public int compareByPrice(Product product1, Product product2) {
        Objects.requireNonNull(product1, "Product1 cannot be null");
        Objects.requireNonNull(product2, "Product2 cannot be null");
        
        return product1.getPrice().compareTo(product2.getPrice());
    }
    
    public boolean isValidRating(double rating) {
        return rating >= 0.0 && rating <= 5.0;
    }
    
    public BigDecimal calculateTotalInventoryValue(List<Product> products) {
        if (products == null || products.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        return products.stream()
            .map(this::calculateInventoryValue)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    public boolean isPriceInRange(Product product, BigDecimal minPrice, BigDecimal maxPrice) {
        Objects.requireNonNull(product, "Product cannot be null");
        Objects.requireNonNull(minPrice, "Min price cannot be null");
        Objects.requireNonNull(maxPrice, "Max price cannot be null");
        
        BigDecimal price = product.getPrice();
        return price.compareTo(minPrice) >= 0 && price.compareTo(maxPrice) <= 0;
    }
}