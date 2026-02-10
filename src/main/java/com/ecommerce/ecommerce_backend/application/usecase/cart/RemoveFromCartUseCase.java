package com.ecommerce.ecommerce_backend.application.usecase.cart;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;

import java.util.Objects;
import java.util.UUID;

public class RemoveFromCartUseCase {
    
    public Cart execute(UUID userId, UUID itemId) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(itemId, "Item ID cannot be null");
        
        Cart cart = Cart.builder()
            .userId(userId)
            .build();
        
        cart.removeItem(itemId);
        
        return cart;
    }
}