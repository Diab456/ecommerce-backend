package com.ecommerce.ecommerce_backend.application.usecase.admin;

import com.ecommerce.ecommerce_backend.domain.model.user.User;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ManageUsersUseCase {
    
    public List<User> getAllUsers(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
        
        return List.of();
    }
    
    public User suspendUser(UUID userId) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        
        User user = User.builder()
            .id(userId)
            .build();
        
        user.suspend();
        
        return user;
    }
    
    public User activateUser(UUID userId) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        
        User user = User.builder()
            .id(userId)
            .build();
        
        user.activate();
        
        return user;
    }
}