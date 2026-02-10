package com.ecommerce.ecommerce_backend.api;

import com.ecommerce.ecommerce_backend.api.auth.AuthController;
import com.ecommerce.ecommerce_backend.application.dto.request.auth.LoginRequest;
import com.ecommerce.ecommerce_backend.application.dto.request.auth.RegisterRequest;
import com.ecommerce.ecommerce_backend.application.dto.response.auth.AuthResponse;
import com.ecommerce.ecommerce_backend.application.port.in.AuthServicePort;
import com.ecommerce.ecommerce_backend.domain.model.user.Role;
import com.ecommerce.ecommerce_backend.domain.model.user.User;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {
    
    @Mock
    private AuthServicePort authService;
    
    @InjectMocks
    private AuthController authController;
    
    @Test
    void testRegister_WithValidData_ShouldReturnCreated() {
        RegisterRequest request = new RegisterRequest(
            "Ahmed",
            "Mohamed",
            "ahmed@example.com",
            "Password123!",
            "Password123!"
        );
        
        User mockUser = User.builder()
            .firstName("Ahmed")
            .lastName("Mohamed")
            .email("ahmed@example.com")
            .password("hashedPassword")
            .roles(Set.of(Role.USER))
            .build();
        
        when(authService.register(any(RegisterRequest.class)))
            .thenReturn(mockUser);
        
        ResponseEntity<?> response = authController.register(request);
        
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testLogin_WithValidCredentials_ShouldReturnToken() {
        LoginRequest request = new LoginRequest("ahmed@example.com", "Password123!");
        
        AuthResponse mockAuthResponse = new AuthResponse(
            "mock-jwt-token",
            "mock-refresh-token",
            "Bearer",
            86400L
        );
        
        when(authService.login(any(LoginRequest.class)))
            .thenReturn(mockAuthResponse);
        
        ResponseEntity<?> response = authController.login(request);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testRefreshToken_WithValidToken_ShouldReturnNewToken() {
        AuthResponse mockAuthResponse = new AuthResponse(
            "new-mock-jwt-token",
            "new-refresh-token",
            "Bearer",
            86400L
        );
        
        when(authService.refreshToken(any(String.class)))
            .thenReturn(mockAuthResponse);
        
        ResponseEntity<?> response = authController.refreshToken("old-refresh-token");
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testLogout_ShouldReturnSuccess() {
        ResponseEntity<?> response = authController.logout("Bearer mock-token");
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
}