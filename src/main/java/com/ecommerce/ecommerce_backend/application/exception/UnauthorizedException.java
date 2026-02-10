package com.ecommerce.ecommerce_backend.application.exception;

public class UnauthorizedException extends ApplicationException {
    
    public UnauthorizedException(String message) {
        super(message);
    }
    
    public UnauthorizedException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static UnauthorizedException invalidCredentials() {
        return new UnauthorizedException("Invalid email or password");
    }
    
    public static UnauthorizedException tokenExpired() {
        return new UnauthorizedException("Token has expired");
    }
    
    public static UnauthorizedException invalidToken() {
        return new UnauthorizedException("Invalid token");
    }
    
    public static UnauthorizedException accessDenied() {
        return new UnauthorizedException("Access denied");
    }
}