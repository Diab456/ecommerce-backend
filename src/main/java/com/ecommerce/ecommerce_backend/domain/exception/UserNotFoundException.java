package com.ecommerce.ecommerce_backend.domain.exception;

import java.util.UUID;

public class UserNotFoundException extends DomainException {
    
    public UserNotFoundException(UUID userId) {
        super("User not found with ID: " + userId);
    }
    
    public UserNotFoundException(String email) {
        super("User not found with email: " + email);
    }
    
    public UserNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}