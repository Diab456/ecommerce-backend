package com.ecommerce.ecommerce_backend.domain.event;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class PaymentCompletedEvent {
    
    private final UUID eventId;
    private final UUID paymentId;
    private final UUID orderId;
    private final UUID userId;
    private final BigDecimal amount;
    private final String transactionId;
    private final LocalDateTime occurredAt;
    
    private PaymentCompletedEvent(UUID eventId, UUID paymentId, UUID orderId, 
                                  UUID userId, BigDecimal amount, String transactionId, 
                                  LocalDateTime occurredAt) {
        this.eventId = eventId;
        this.paymentId = paymentId;
        this.orderId = orderId;
        this.userId = userId;
        this.amount = amount;
        this.transactionId = transactionId;
        this.occurredAt = occurredAt;
    }
    
    public static PaymentCompletedEvent of(UUID paymentId, UUID orderId, UUID userId, 
                                          BigDecimal amount, String transactionId) {
        Objects.requireNonNull(paymentId, "Payment ID cannot be null");
        Objects.requireNonNull(orderId, "Order ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        
        return new PaymentCompletedEvent(
            UUID.randomUUID(),
            paymentId,
            orderId,
            userId,
            amount,
            transactionId,
            LocalDateTime.now()
        );
    }
    
    public UUID getEventId() {
        return eventId;
    }
    
    public UUID getPaymentId() {
        return paymentId;
    }
    
    public UUID getOrderId() {
        return orderId;
    }
    
    public UUID getUserId() {
        return userId;
    }
    
    public BigDecimal getAmount() {
        return amount;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
    
    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PaymentCompletedEvent that = (PaymentCompletedEvent) o;
        return Objects.equals(eventId, that.eventId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }
    
    @Override
    public String toString() {
        return "PaymentCompletedEvent{" +
                "eventId=" + eventId +
                ", paymentId=" + paymentId +
                ", orderId=" + orderId +
                ", amount=" + amount +
                ", occurredAt=" + occurredAt +
                '}';
    }
}