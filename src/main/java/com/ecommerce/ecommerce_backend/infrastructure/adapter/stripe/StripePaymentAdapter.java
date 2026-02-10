package com.ecommerce.ecommerce_backend.infrastructure.adapter.stripe;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class StripePaymentAdapter {
    
    public String createPaymentIntent(BigDecimal amount, String currency) {
        long amountInCents = amount.multiply(new BigDecimal("100")).longValue();
        return "pi_" + System.currentTimeMillis() + "_" + amountInCents + "_" + currency;
    }
    
    public boolean confirmPayment(String paymentIntentId) {
        return paymentIntentId != null && !paymentIntentId.isEmpty();
    }
    
    public String refundPayment(String paymentIntentId, BigDecimal amount) {
        long refundAmount = amount.multiply(new BigDecimal("100")).longValue();
        return "re_" + System.currentTimeMillis() + "_" + refundAmount;
    }
}