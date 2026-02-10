package com.ecommerce.ecommerce_backend.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.PaymentEntity;

@Repository
public interface PaymentJpaRepository extends JpaRepository<PaymentEntity, UUID> {
    
    Optional<PaymentEntity> findByOrderId(UUID orderId);
    
    Optional<PaymentEntity> findByExternalTransactionId(String transactionId);
    
    List<PaymentEntity> findByUserId(UUID userId);
    
    List<PaymentEntity> findByStatus(String status);
}