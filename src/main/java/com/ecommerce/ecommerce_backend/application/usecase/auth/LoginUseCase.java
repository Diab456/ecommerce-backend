package com.ecommerce.ecommerce_backend.application.usecase.auth;

import java.util.Objects;

public class LoginUseCase {
    
    public String execute(String email, String password) {
        Objects.requireNonNull(email, "Email cannot be null");
        Objects.requireNonNull(password, "Password cannot be null");
        
        if (email.isBlank() || password.isBlank()) {
            throw new IllegalArgumentException("Email and password cannot be empty");
        }
        
        return "jwt-token-placeholder";
    }
}