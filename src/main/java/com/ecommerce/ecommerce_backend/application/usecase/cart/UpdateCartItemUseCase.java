package com.ecommerce.ecommerce_backend.application.usecase.cart;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;

import java.util.Objects;
import java.util.UUID;

public class UpdateCartItemUseCase {
    
    public Cart execute(UUID userId, UUID itemId, int newQuantity) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(itemId, "Item ID cannot be null");
        
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        
        Cart cart = Cart.builder()
            .userId(userId)
            .build();
        
        cart.updateItemQuantity(itemId, newQuantity);
        
        return cart;
    }
}