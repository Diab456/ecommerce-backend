package com.ecommerce.ecommerce_backend.domain.exception;

import java.util.UUID;

public class InvalidOrderException extends DomainException {
    
    public InvalidOrderException(String message) {
        super(message);
    }
    
    public InvalidOrderException(UUID orderId, String reason) {
        super("Invalid order with ID: " + orderId + ". Reason: " + reason);
    }
    
    public InvalidOrderException(String message, Throwable cause) {
        super(message, cause);
    }
}