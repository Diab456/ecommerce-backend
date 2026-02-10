package com.ecommerce.ecommerce_backend.infrastructure.adapter.web;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.PaymentRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentStatus;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.PaymentEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper.PaymentEntityMapper;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.repository.PaymentJpaRepository;

@Component
public class PaymentRepositoryAdapter implements PaymentRepositoryPort {
    
    private final PaymentJpaRepository jpaRepository;
    private final PaymentEntityMapper mapper;
    
    public PaymentRepositoryAdapter(PaymentJpaRepository jpaRepository, PaymentEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Payment save(Payment payment) {
        PaymentEntity entity = mapper.toEntity(payment);
        PaymentEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Payment> findById(UUID paymentId) {
        return jpaRepository.findById(paymentId)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Payment> findByOrderId(UUID orderId) {
        return jpaRepository.findByOrderId(orderId)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Payment> findByTransactionId(String transactionId) {
        return jpaRepository.findByExternalTransactionId(transactionId)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Payment> findByUserId(UUID userId) {
        return jpaRepository.findByUserId(userId)
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Payment> findByStatus(PaymentStatus status) {
        return jpaRepository.findByStatus(status.name())
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void delete(UUID paymentId) {
        jpaRepository.deleteById(paymentId);
    }
}