package com.ecommerce.ecommerce_backend.application.port.in;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;

import java.math.BigDecimal;
import java.util.UUID;

public interface CartServicePort {
    
    Cart addToCart(UUID userId, UUID productId, String productName, 
                  BigDecimal unitPrice, int quantity);
    
    Cart getCart(UUID userId);
    
    Cart updateCartItem(UUID userId, UUID itemId, int newQuantity);
    
    Cart removeFromCart(UUID userId, UUID itemId);
    
    void clearCart(UUID userId);
}