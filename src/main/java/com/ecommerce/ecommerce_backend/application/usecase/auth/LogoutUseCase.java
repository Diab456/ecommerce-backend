package com.ecommerce.ecommerce_backend.application.usecase.auth;

import java.util.Objects;
import java.util.UUID;

public class LogoutUseCase {
    
    public void execute(UUID userId, String token) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(token, "Token cannot be null");
        
        if (token.isBlank()) {
            throw new IllegalArgumentException("Token cannot be empty");
        }
    }
}