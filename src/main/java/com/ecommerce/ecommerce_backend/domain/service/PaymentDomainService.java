package com.ecommerce.ecommerce_backend.domain.service;

import com.ecommerce.ecommerce_backend.domain.model.payment.Payment;
import com.ecommerce.ecommerce_backend.domain.model.payment.PaymentMethod;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class PaymentDomainService {
    
    private static final BigDecimal MIN_PAYMENT_AMOUNT = new BigDecimal("1.00");
    private static final BigDecimal MAX_PAYMENT_AMOUNT = new BigDecimal("50000.00");
    
    public boolean isValidPaymentAmount(BigDecimal amount) {
        if (amount == null) {
            return false;
        }
        
        return amount.compareTo(MIN_PAYMENT_AMOUNT) >= 0 && 
               amount.compareTo(MAX_PAYMENT_AMOUNT) <= 0;
    }
    
    public boolean canBeRefunded(Payment payment, LocalDateTime currentTime) {
        Objects.requireNonNull(payment, "Payment cannot be null");
        Objects.requireNonNull(currentTime, "Current time cannot be null");
        
        if (!payment.isCompleted()) {
            return false;
        }
        
        long daysSincePayment = ChronoUnit.DAYS.between(
            payment.getCompletedAt(), 
            currentTime
        );
        
        return daysSincePayment <= 90;
    }
    
    public BigDecimal calculateTransactionFee(BigDecimal amount, PaymentMethod paymentMethod) {
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(paymentMethod, "Payment method cannot be null");
        
        BigDecimal feePercentage = switch (paymentMethod) {
            case CREDIT_CARD, DEBIT_CARD, STRIPE -> new BigDecimal("0.029");
            case PAYPAL -> new BigDecimal("0.034");
            case CASH_ON_DELIVERY -> BigDecimal.ZERO;
        };
        
        return amount.multiply(feePercentage).setScale(2, RoundingMode.HALF_UP);
    }
    
    public boolean hasExpired(Payment payment, LocalDateTime currentTime) {
        Objects.requireNonNull(payment, "Payment cannot be null");
        Objects.requireNonNull(currentTime, "Current time cannot be null");
        
        return currentTime.isAfter(payment.getExpiresAt());
    }
    
    public LocalDateTime extendExpiration(LocalDateTime currentExpiry, int extensionMinutes) {
        Objects.requireNonNull(currentExpiry, "Current expiry cannot be null");
        
        if (extensionMinutes <= 0 || extensionMinutes > 60) {
            throw new IllegalArgumentException("Extension must be between 1 and 60 minutes");
        }
        
        return currentExpiry.plusMinutes(extensionMinutes);
    }
    
    public int compareByAmount(Payment payment1, Payment payment2) {
        Objects.requireNonNull(payment1, "Payment1 cannot be null");
        Objects.requireNonNull(payment2, "Payment2 cannot be null");
        
        return payment1.getAmount().compareTo(payment2.getAmount());
    }
}