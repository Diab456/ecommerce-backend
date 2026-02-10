package com.ecommerce.ecommerce_backend.application.usecase.payment;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentMethod;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class ProcessPaymentUseCase {
    
    public Payment execute(UUID orderId, UUID userId, BigDecimal amount, PaymentMethod paymentMethod) {
        Objects.requireNonNull(orderId, "Order ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(paymentMethod, "Payment method cannot be null");
        
        Payment payment = Payment.builder()
            .orderId(orderId)
            .userId(userId)
            .amount(amount)
            .paymentMethod(paymentMethod)
            .build();
        
        payment.process();
        
        return payment;
    }
}