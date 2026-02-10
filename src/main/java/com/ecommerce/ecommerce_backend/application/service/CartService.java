package com.ecommerce.ecommerce_backend.application.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.ecommerce_backend.application.port.in.CartServicePort;
import com.ecommerce.ecommerce_backend.application.port.out.CartRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.domain.model.cart.CartItem;

@Service
@Transactional
public class CartService implements CartServicePort {
    
    private final CartRepositoryPort cartRepository;
    
    public CartService(CartRepositoryPort cartRepository) {
        this.cartRepository = cartRepository;
    }
    
    @Override
    public Cart addToCart(UUID userId, UUID productId, String productName,
                         BigDecimal unitPrice, int quantity) {
        
        Cart cart = cartRepository.findByUserId(userId)
            .orElseGet(() -> Cart.builder().userId(userId).build());
        
        CartItem item = CartItem.builder()
            .productId(productId)
            .productName(productName)
            .unitPrice(unitPrice)
            .quantity(quantity)
            .build();
        
        cart.addItem(item);
        
        return cartRepository.save(cart);
    }
    
    @Override
    public Cart getCart(UUID userId) {
        return cartRepository.findByUserId(userId)
            .orElseGet(() -> Cart.builder().userId(userId).build());
    }
    
    @Override
    public Cart updateCartItem(UUID userId, UUID itemId, int newQuantity) {
        Cart cart = getCart(userId);
        cart.updateItemQuantity(itemId, newQuantity);
        return cartRepository.save(cart);
    }
    
    @Override
    public Cart removeFromCart(UUID userId, UUID itemId) {
        Cart cart = getCart(userId);
        cart.removeItem(itemId);
        return cartRepository.save(cart);
    }
    
    @Override
    public void clearCart(UUID userId) {
        cartRepository.deleteByUserId(userId);
    }
}