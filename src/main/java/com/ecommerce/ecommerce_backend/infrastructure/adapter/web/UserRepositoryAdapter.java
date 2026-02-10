package com.ecommerce.ecommerce_backend.infrastructure.adapter.web;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.UserRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.user.User;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.UserEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper.UserEntityMapper;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.repository.UserJpaRepository;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {
    
    private final UserJpaRepository jpaRepository;
    private final UserEntityMapper mapper;
    
    public UserRepositoryAdapter(UserJpaRepository jpaRepository, UserEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public User save(User user) {
        UserEntity entity = mapper.toEntity(user);
        UserEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<User> findById(UUID userId) {
        return jpaRepository.findById(userId)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<User> findByEmail(String email) {
        return jpaRepository.findByEmail(email)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<User> findAll(int page, int size) {
        return jpaRepository.findAll(PageRequest.of(page, size))
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void delete(UUID userId) {
        jpaRepository.deleteById(userId);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }
}