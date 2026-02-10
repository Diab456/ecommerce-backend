package com.ecommerce.ecommerce_backend.application.usecase.payment;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;

import java.util.Objects;
import java.util.UUID;

public class VerifyPaymentUseCase {
    
    public Payment execute(UUID paymentId, String transactionId) {
        Objects.requireNonNull(paymentId, "Payment ID cannot be null");
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        
        if (transactionId.isBlank()) {
            throw new IllegalArgumentException("Transaction ID cannot be empty");
        }
        
        Payment payment = Payment.builder()
            .id(paymentId)
            .build();
        
        payment.complete(transactionId, null);
        
        return payment;
    }
}