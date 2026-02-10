package com.ecommerce.ecommerce_backend.domain.event;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class OrderCreatedEvent {
    
    private final UUID eventId;
    private final UUID orderId;
    private final UUID userId;
    private final LocalDateTime occurredAt;
    
    private OrderCreatedEvent(UUID eventId, UUID orderId, UUID userId, LocalDateTime occurredAt) {
        this.eventId = eventId;
        this.orderId = orderId;
        this.userId = userId;
        this.occurredAt = occurredAt;
    }
    
    public static OrderCreatedEvent of(UUID orderId, UUID userId) {
        Objects.requireNonNull(orderId, "Order ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        
        return new OrderCreatedEvent(
            UUID.randomUUID(),
            orderId,
            userId,
            LocalDateTime.now()
        );
    }
    
    public UUID getEventId() {
        return eventId;
    }
    
    public UUID getOrderId() {
        return orderId;
    }
    
    public UUID getUserId() {
        return userId;
    }
    
    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderCreatedEvent that = (OrderCreatedEvent) o;
        return Objects.equals(eventId, that.eventId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }
    
    @Override
    public String toString() {
        return "OrderCreatedEvent{" +
                "eventId=" + eventId +
                ", orderId=" + orderId +
                ", userId=" + userId +
                ", occurredAt=" + occurredAt +
                '}';
    }
}