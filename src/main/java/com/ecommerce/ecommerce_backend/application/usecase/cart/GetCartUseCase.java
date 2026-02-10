package com.ecommerce.ecommerce_backend.application.usecase.cart;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;

import java.util.Objects;
import java.util.UUID;

public class GetCartUseCase {
    
    public Cart execute(UUID userId) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        
        return Cart.builder()
            .userId(userId)
            .build();
    }
}