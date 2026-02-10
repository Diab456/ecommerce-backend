package com.ecommerce.ecommerce_backend.application.usecase.auth;

import java.util.Objects;

public class RefreshTokenUseCase {
    
    public String execute(String refreshToken) {
        Objects.requireNonNull(refreshToken, "Refresh token cannot be null");
        
        if (refreshToken.isBlank()) {
            throw new IllegalArgumentException("Refresh token cannot be empty");
        }
        
        return "new-jwt-token-placeholder";
    }
}