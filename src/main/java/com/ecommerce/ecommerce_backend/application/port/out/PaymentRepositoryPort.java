package com.ecommerce.ecommerce_backend.application.port.out;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepositoryPort {
    
    Payment save(Payment payment);
    
    Optional<Payment> findById(UUID paymentId);
    
    Optional<Payment> findByOrderId(UUID orderId);
    
    Optional<Payment> findByTransactionId(String transactionId);
    
    List<Payment> findByUserId(UUID userId);
    
    List<Payment> findByStatus(PaymentStatus status);
    
    void delete(UUID paymentId);
}