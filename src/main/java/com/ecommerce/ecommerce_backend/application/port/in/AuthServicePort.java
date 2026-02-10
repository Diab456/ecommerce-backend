package com.ecommerce.ecommerce_backend.application.port.in;

import com.ecommerce.ecommerce_backend.application.dto.request.auth.LoginRequest;
import com.ecommerce.ecommerce_backend.application.dto.request.auth.RegisterRequest;
import com.ecommerce.ecommerce_backend.application.dto.response.auth.AuthResponse;
import com.ecommerce.ecommerce_backend.domain.model.user.User;

public interface AuthServicePort {
    
    User register(RegisterRequest request);
    
    AuthResponse login(LoginRequest request);
    
    AuthResponse refreshToken(String refreshToken);
    
    void logout(String token);
}