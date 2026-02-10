package com.ecommerce.ecommerce_backend.application.usecase.payment;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;

import java.util.Objects;
import java.util.UUID;

public class RefundPaymentUseCase {
    
    public Payment execute(UUID paymentId, String reason) {
        Objects.requireNonNull(paymentId, "Payment ID cannot be null");
        Objects.requireNonNull(reason, "Refund reason cannot be null");
        
        if (reason.isBlank()) {
            throw new IllegalArgumentException("Refund reason cannot be empty");
        }
        
        Payment payment = Payment.builder()
            .id(paymentId)
            .build();
        
        payment.refund(reason);
        
        return payment;
    }
}