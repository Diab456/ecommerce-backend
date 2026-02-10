package com.ecommerce.ecommerce_backend.application.usecase.cart;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.domain.model.cart.CartItem;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class AddToCartUseCase {
    
    public Cart execute(UUID userId, UUID productId, String productName, 
                       BigDecimal unitPrice, int quantity) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(productId, "Product ID cannot be null");
        Objects.requireNonNull(productName, "Product name cannot be null");
        Objects.requireNonNull(unitPrice, "Unit price cannot be null");
        
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        
        Cart cart = Cart.builder()
            .userId(userId)
            .build();
        
        CartItem item = CartItem.builder()
            .productId(productId)
            .productName(productName)
            .unitPrice(unitPrice)
            .quantity(quantity)
            .build();
        
        cart.addItem(item);
        
        return cart;
    }
}