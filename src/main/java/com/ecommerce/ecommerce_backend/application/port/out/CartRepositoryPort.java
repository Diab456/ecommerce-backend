package com.ecommerce.ecommerce_backend.application.port.out;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;

import java.util.Optional;
import java.util.UUID;

public interface CartRepositoryPort {
    
    Cart save(Cart cart);
    
    Optional<Cart> findById(UUID cartId);
    
    Optional<Cart> findByUserId(UUID userId);
    
    void delete(UUID cartId);
    
    void deleteByUserId(UUID userId);
}