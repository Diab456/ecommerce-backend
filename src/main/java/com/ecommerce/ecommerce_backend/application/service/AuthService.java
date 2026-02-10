package com.ecommerce.ecommerce_backend.application.service;

import java.util.Set;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce_backend.application.dto.request.auth.LoginRequest;
import com.ecommerce.ecommerce_backend.application.dto.request.auth.RegisterRequest;
import com.ecommerce.ecommerce_backend.application.dto.response.auth.AuthResponse;
import com.ecommerce.ecommerce_backend.application.port.in.AuthServicePort;
import com.ecommerce.ecommerce_backend.application.port.out.UserRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.user.Role;
import com.ecommerce.ecommerce_backend.domain.model.user.User;
import com.ecommerce.ecommerce_backend.infrastructure.config.security.JwtTokenProvider;

@Service
public class AuthService implements AuthServicePort {
    
    private final UserRepositoryPort userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    
    public AuthService(UserRepositoryPort userRepository,
                      PasswordEncoder passwordEncoder,
                      AuthenticationManager authenticationManager,
                      JwtTokenProvider jwtTokenProvider) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
    }
    
    @Override
    public User register(RegisterRequest request) {
        User user = User.builder()
            .firstName(request.getFirstName())
            .lastName(request.getLastName())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .roles(Set.of(Role.USER))
            .build();
        
        return userRepository.save(user);
    }
    
    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        
        String token = jwtTokenProvider.generateToken(authentication);
        String refreshToken = jwtTokenProvider.generateRefreshToken(request.getEmail());
        
        return new AuthResponse(token, refreshToken, "Bearer", 86400L);
    }
    
    @Override
    public AuthResponse refreshToken(String refreshToken) {
        String username = jwtTokenProvider.getUsernameFromToken(refreshToken);
        String newToken = jwtTokenProvider.generateRefreshToken(username);
        
        return new AuthResponse(newToken, refreshToken, "Bearer", 86400L);
    }
    
    @Override
    public void logout(String token) {
        // Implement token blacklist if needed
    }
}