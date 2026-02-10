package com.ecommerce.ecommerce_backend.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.OrderEntity;

@Repository
public interface OrderJpaRepository extends JpaRepository<OrderEntity, UUID> {
    
    Optional<OrderEntity> findByOrderNumber(String orderNumber);
    
    List<OrderEntity> findByUserId(UUID userId);
    
    List<OrderEntity> findByStatus(String status);
}