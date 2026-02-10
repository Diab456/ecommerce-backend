package com.ecommerce.ecommerce_backend.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.ecommerce.ecommerce_backend.application.usecase.auth.RegisterUserUseCase;
import com.ecommerce.ecommerce_backend.domain.model.user.Role;
import com.ecommerce.ecommerce_backend.domain.model.user.User;

class RegisterUserUseCaseTest {
    
    private final RegisterUserUseCase registerUserUseCase = new RegisterUserUseCase();
    
    @Test
    void testExecute_WithValidData_ShouldCreateUser() {
        User user = registerUserUseCase.execute(
            "Ahmed",
            "Mohamed",
            "ahmed@example.com",
            "Password123!"
        );
        
        assertNotNull(user);
        assertEquals("Ahmed", user.getFirstName());
        assertEquals("Mohamed", user.getLastName());
        assertEquals("ahmed@example.com", user.getEmail());
        assertTrue(user.getRoles().contains(Role.USER));
    }
    
    @Test
    void testExecute_WithNullFirstName_ShouldThrowException() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            registerUserUseCase.execute(
                null,
                "Mohamed",
                "ahmed@example.com",
                "Password123!"
            );
        });
        assertNotNull(exception);
    }
    
    @Test
    void testExecute_WithNullEmail_ShouldThrowException() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            registerUserUseCase.execute(
                "Ahmed",
                "Mohamed",
                null,
                "Password123!"
            );
        });
        assertNotNull(exception);
    }
    
    @Test
    void testExecute_CreatedUserShouldBeActive() {
        User user = registerUserUseCase.execute(
            "Ahmed",
            "Mohamed",
            "ahmed@example.com",
            "Password123!"
        );
        
        assertTrue(user.isActive());
    }
}