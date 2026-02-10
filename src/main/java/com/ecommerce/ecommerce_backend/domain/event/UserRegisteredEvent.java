package com.ecommerce.ecommerce_backend.domain.event;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class UserRegisteredEvent {
    
    private final UUID eventId;
    private final UUID userId;
    private final String email;
    private final String fullName;
    private final LocalDateTime occurredAt;
    
    private UserRegisteredEvent(UUID eventId, UUID userId, String email, 
                               String fullName, LocalDateTime occurredAt) {
        this.eventId = eventId;
        this.userId = userId;
        this.email = email;
        this.fullName = fullName;
        this.occurredAt = occurredAt;
    }
    
    public static UserRegisteredEvent of(UUID userId, String email, String fullName) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(email, "Email cannot be null");
        Objects.requireNonNull(fullName, "Full name cannot be null");
        
        return new UserRegisteredEvent(
            UUID.randomUUID(),
            userId,
            email,
            fullName,
            LocalDateTime.now()
        );
    }
    
    public UUID getEventId() {
        return eventId;
    }
    
    public UUID getUserId() {
        return userId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getFullName() {
        return fullName;
    }
    
    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserRegisteredEvent that = (UserRegisteredEvent) o;
        return Objects.equals(eventId, that.eventId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(eventId);
    }
    
    @Override
    public String toString() {
        return "UserRegisteredEvent{" +
                "eventId=" + eventId +
                ", userId=" + userId +
                ", email='" + email + '\'' +
                ", occurredAt=" + occurredAt +
                '}';
    }
}