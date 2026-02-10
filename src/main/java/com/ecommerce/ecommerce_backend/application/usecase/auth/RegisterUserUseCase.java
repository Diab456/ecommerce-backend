package com.ecommerce.ecommerce_backend.application.usecase.auth;

import com.ecommerce.ecommerce_backend.domain.model.user.User;
import com.ecommerce.ecommerce_backend.domain.model.user.Role;

import java.util.Objects;
import java.util.Set;

public class RegisterUserUseCase {
    
    public User execute(String firstName, String lastName, String email, String password) {
        Objects.requireNonNull(firstName, "First name cannot be null");
        Objects.requireNonNull(lastName, "Last name cannot be null");
        Objects.requireNonNull(email, "Email cannot be null");
        Objects.requireNonNull(password, "Password cannot be null");
        
        User user = User.builder()
            .firstName(firstName)
            .lastName(lastName)
            .email(email)
            .password(password)
            .roles(Set.of(Role.USER))
            .build();
        
        return user;
    }
}