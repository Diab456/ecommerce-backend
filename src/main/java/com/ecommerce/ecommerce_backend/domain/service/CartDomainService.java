package com.ecommerce.ecommerce_backend.domain.service;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.domain.model.cart.CartItem;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class CartDomainService {
    
    private static final int MAX_CART_ITEMS = 50;
    private static final BigDecimal MAX_CART_VALUE = new BigDecimal("100000");
    
    public boolean canAddProduct(Cart cart, Product product, int quantity) {
        Objects.requireNonNull(cart, "Cart cannot be null");
        Objects.requireNonNull(product, "Product cannot be null");
        
        if (cart.isExpired()) {
            return false;
        }
        
        if (quantity <= 0) {
            return false;
        }
        
        if (!product.isAvailable()) {
            return false;
        }
        
        if (!product.hasStock(quantity)) {
            return false;
        }
        
        return cart.getItemCount() < MAX_CART_ITEMS;
    }
    
    public BigDecimal calculateAmountForFreeShipping(Cart cart, BigDecimal freeShippingThreshold) {
        Objects.requireNonNull(cart, "Cart cannot be null");
        Objects.requireNonNull(freeShippingThreshold, "Threshold cannot be null");
        
        BigDecimal currentTotal = cart.getTotalAmount();
        
        if (currentTotal.compareTo(freeShippingThreshold) >= 0) {
            return BigDecimal.ZERO;
        }
        
        return freeShippingThreshold.subtract(currentTotal);
    }
    
    public boolean exceedsMaxValue(Cart cart) {
        Objects.requireNonNull(cart, "Cart cannot be null");
        
        return cart.getTotalAmount().compareTo(MAX_CART_VALUE) > 0;
    }
    
    public void mergeCarts(Cart sourceCart, Cart targetCart) {
        Objects.requireNonNull(sourceCart, "Source cart cannot be null");
        Objects.requireNonNull(targetCart, "Target cart cannot be null");
        
        if (!sourceCart.getUserId().equals(targetCart.getUserId())) {
            throw new IllegalArgumentException("Cannot merge carts from different users");
        }
        
        for (CartItem item : sourceCart.getItems()) {
            targetCart.addItem(item);
        }
    }
    
    public BigDecimal calculateSavingsPercentage(BigDecimal originalPrice, BigDecimal currentPrice) {
        Objects.requireNonNull(originalPrice, "Original price cannot be null");
        Objects.requireNonNull(currentPrice, "Current price cannot be null");
        
        if (originalPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Original price must be positive");
        }
        
        if (currentPrice.compareTo(originalPrice) > 0) {
            throw new IllegalArgumentException("Current price cannot exceed original price");
        }
        
        BigDecimal savings = originalPrice.subtract(currentPrice);
        return savings.multiply(new BigDecimal("100"))
            .divide(originalPrice, 2, RoundingMode.HALF_UP);
    }
}