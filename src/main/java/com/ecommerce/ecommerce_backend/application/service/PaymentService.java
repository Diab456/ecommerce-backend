package com.ecommerce.ecommerce_backend.application.service;

import java.math.BigDecimal;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce_backend.application.port.in.PaymentServicePort;
import com.ecommerce.ecommerce_backend.application.port.out.PaymentRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentMethod;

@Service
public class PaymentService implements PaymentServicePort {
    
    private final PaymentRepositoryPort paymentRepository;
    
    public PaymentService(PaymentRepositoryPort paymentRepository) {
        this.paymentRepository = paymentRepository;
    }
    
    @Override
    public Payment processPayment(UUID orderId, UUID userId, BigDecimal amount,
                                 PaymentMethod paymentMethod) {
        Payment payment = Payment.builder()
            .orderId(orderId)
            .userId(userId)
            .amount(amount)
            .paymentMethod(paymentMethod)
            .build();
        
        payment.process();
        return paymentRepository.save(payment);
    }
    
    @Override
    public Payment verifyPayment(UUID paymentId, String transactionId) {
        Payment payment = getPaymentById(paymentId);
        payment.complete(transactionId, null);
        return paymentRepository.save(payment);
    }
    
    @Override
    public Payment refundPayment(UUID paymentId, String reason) {
        Payment payment = getPaymentById(paymentId);
        payment.refund(reason);
        return paymentRepository.save(payment);
    }
    
    @Override
    public Payment getPaymentById(UUID paymentId) {
        return paymentRepository.findById(paymentId)
            .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
    
    @Override
    public Payment getPaymentByOrderId(UUID orderId) {
        return paymentRepository.findByOrderId(orderId)
            .orElseThrow(() -> new RuntimeException("Payment not found for order"));
    }
}