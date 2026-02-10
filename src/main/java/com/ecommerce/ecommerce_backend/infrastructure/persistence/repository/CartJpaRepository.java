package com.ecommerce.ecommerce_backend.infrastructure.persistence.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.CartEntity;

@Repository
public interface CartJpaRepository extends JpaRepository<CartEntity, UUID> {
    
    Optional<CartEntity> findByUserId(UUID userId);
    
    void deleteByUserId(UUID userId);
}