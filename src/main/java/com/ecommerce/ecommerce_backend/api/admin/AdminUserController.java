package com.ecommerce.ecommerce_backend.api.admin;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.response.auth.UserResponse;
import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.port.out.UserRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.user.User;

@RestController
@RequestMapping("/api/admin/users")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUserController {
    
    private final UserRepositoryPort userRepository;
    
    public AdminUserController(UserRepositoryPort userRepository) {
        this.userRepository = userRepository;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<User> users = userRepository.findAll(page, size);
        
        List<UserResponse> response = users.stream()
            .map(this::toUserResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Users retrieved successfully", response));
    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserResponse>> getUser(@PathVariable UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        return ResponseEntity.ok(ApiResponse.success("User retrieved successfully", toUserResponse(user)));
    }
    
    @PutMapping("/{userId}/suspend")
    public ResponseEntity<ApiResponse<UserResponse>> suspendUser(@PathVariable UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.suspend();
        userRepository.save(user);
        
        return ResponseEntity.ok(ApiResponse.success("User suspended successfully", toUserResponse(user)));
    }
    
    @PutMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserResponse>> activateUser(@PathVariable UUID userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.activate();
        userRepository.save(user);
        
        return ResponseEntity.ok(ApiResponse.success("User activated successfully", toUserResponse(user)));
    }
    
    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable UUID userId) {
        userRepository.delete(userId);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
    
    private UserResponse toUserResponse(User user) {
        return new UserResponse(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getRoles().stream().map(Enum::name).collect(Collectors.toSet()),
            user.getStatus().name(),
            user.getCreatedAt()
        );
    }
}