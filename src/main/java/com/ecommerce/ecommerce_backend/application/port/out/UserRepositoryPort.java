package com.ecommerce.ecommerce_backend.application.port.out;

import com.ecommerce.ecommerce_backend.domain.model.user.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepositoryPort {
    
    User save(User user);
    
    Optional<User> findById(UUID userId);
    
    Optional<User> findByEmail(String email);
    
    List<User> findAll(int page, int size);
    
    void delete(UUID userId);
    
    boolean existsByEmail(String email);
}