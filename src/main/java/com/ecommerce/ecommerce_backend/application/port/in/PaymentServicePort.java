package com.ecommerce.ecommerce_backend.application.port.in;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentMethod;

import java.math.BigDecimal;
import java.util.UUID;

public interface PaymentServicePort {
    
    Payment processPayment(UUID orderId, UUID userId, BigDecimal amount, 
                          PaymentMethod paymentMethod);
    
    Payment verifyPayment(UUID paymentId, String transactionId);
    
    Payment refundPayment(UUID paymentId, String reason);
    
    Payment getPaymentById(UUID paymentId);
    
    Payment getPaymentByOrderId(UUID orderId);
}