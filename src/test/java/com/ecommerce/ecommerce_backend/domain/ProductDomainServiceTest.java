package com.ecommerce.ecommerce_backend.domain;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.domain.service.ProductDomainService;

class ProductDomainServiceTest {
    
    private final ProductDomainService productDomainService = new ProductDomainService();
    
    @Test
    void testCalculateDiscountedPrice_WithValidDiscount_ShouldReturnCorrectPrice() {
        Product product = Product.builder()
            .name("Test Product")
            .description("Description")
            .price(new BigDecimal("100.00"))
            .stockQuantity(10)
            .sku("SKU123")
            .category(Category.ELECTRONICS)
            .build();
        
        BigDecimal discountedPrice = productDomainService.calculateDiscountedPrice(
            product, 
            new BigDecimal("20")
        );
        
        assertEquals(new BigDecimal("80.00"), discountedPrice);
    }
    
    @Test
    void testCanFulfillOrder_WhenStockIsAvailable_ShouldReturnTrue() {
        Product product = Product.builder()
            .name("Test Product")
            .description("Description")
            .price(new BigDecimal("100.00"))
            .stockQuantity(10)
            .sku("SKU123")
            .category(Category.ELECTRONICS)
            .build();
        
        boolean result = productDomainService.canFulfillOrder(product, 5);
        
        assertTrue(result);
    }
    
    @Test
    void testIsValidRating_WithValidRating_ShouldReturnTrue() {
        assertTrue(productDomainService.isValidRating(4.5));
        assertTrue(productDomainService.isValidRating(0.0));
        assertTrue(productDomainService.isValidRating(5.0));
    }
    
    @Test
    void testIsValidRating_WithInvalidRating_ShouldReturnFalse() {
        assertFalse(productDomainService.isValidRating(-1.0));
        assertFalse(productDomainService.isValidRating(5.5));
    }
}