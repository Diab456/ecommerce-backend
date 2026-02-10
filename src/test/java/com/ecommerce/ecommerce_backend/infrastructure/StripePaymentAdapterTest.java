package com.ecommerce.ecommerce_backend.infrastructure;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ecommerce.ecommerce_backend.infrastructure.adapter.stripe.StripePaymentAdapter;

@ExtendWith(MockitoExtension.class)
class StripePaymentAdapterTest {
    
    @InjectMocks
    private StripePaymentAdapter stripePaymentAdapter;
    
    @Test
    void testCreatePaymentIntent_ShouldReturnPaymentIntentId() {
        BigDecimal amount = new BigDecimal("100.00");
        String currency = "USD";
        
        String paymentIntentId = stripePaymentAdapter.createPaymentIntent(amount, currency);
        
        assertNotNull(paymentIntentId);
        assertTrue(paymentIntentId.startsWith("pi_"));
    }
    
    @Test
    void testCreatePaymentIntent_WithLargeAmount_ShouldReturnValidId() {
        BigDecimal amount = new BigDecimal("5000.00");
        String currency = "EGP";
        
        String paymentIntentId = stripePaymentAdapter.createPaymentIntent(amount, currency);
        
        assertNotNull(paymentIntentId);
        assertTrue(paymentIntentId.contains("500000"));
    }
    
    @Test
    void testConfirmPayment_WithValidId_ShouldReturnTrue() {
        String paymentIntentId = "pi_123456789";
        
        boolean result = stripePaymentAdapter.confirmPayment(paymentIntentId);
        
        assertTrue(result);
    }
    
    @Test
    void testConfirmPayment_WithNullId_ShouldReturnFalse() {
        boolean result = stripePaymentAdapter.confirmPayment(null);
        
        assertFalse(result);
    }
    
    @Test
    void testConfirmPayment_WithEmptyId_ShouldReturnFalse() {
        boolean result = stripePaymentAdapter.confirmPayment("");
        
        assertFalse(result);
    }
    
    @Test
    void testRefundPayment_ShouldReturnRefundId() {
        String paymentIntentId = "pi_123456789";
        BigDecimal amount = new BigDecimal("50.00");
        
        String refundId = stripePaymentAdapter.refundPayment(paymentIntentId, amount);
        
        assertNotNull(refundId);
        assertTrue(refundId.startsWith("re_"));
    }
    
    @Test
    void testRefundPayment_WithLargeAmount_ShouldReturnValidRefundId() {
        String paymentIntentId = "pi_123456789";
        BigDecimal amount = new BigDecimal("1000.00");
        
        String refundId = stripePaymentAdapter.refundPayment(paymentIntentId, amount);
        
        assertNotNull(refundId);
        assertTrue(refundId.contains("100000"));
    }
}