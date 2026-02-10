package com.ecommerce.ecommerce_backend.infrastructure.adapter.web;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.CartRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.CartEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper.CartEntityMapper;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.repository.CartJpaRepository;

@Component
public class CartRepositoryAdapter implements CartRepositoryPort {
    
    private final CartJpaRepository jpaRepository;
    private final CartEntityMapper mapper;
    
    public CartRepositoryAdapter(CartJpaRepository jpaRepository, CartEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Cart save(Cart cart) {
        CartEntity entity = mapper.toEntity(cart);
        CartEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Cart> findById(UUID cartId) {
        return jpaRepository.findById(cartId)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Cart> findByUserId(UUID userId) {
        return jpaRepository.findByUserId(userId)
            .map(mapper::toDomain);
    }
    
    @Override
    public void delete(UUID cartId) {
        jpaRepository.deleteById(cartId);
    }
    
    @Override
    public void deleteByUserId(UUID userId) {
        jpaRepository.deleteByUserId(userId);
    }
}