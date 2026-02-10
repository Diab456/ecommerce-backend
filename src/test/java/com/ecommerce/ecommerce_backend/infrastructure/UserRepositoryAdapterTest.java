package com.ecommerce.ecommerce_backend.infrastructure;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ecommerce.ecommerce_backend.domain.model.user.Role;
import com.ecommerce.ecommerce_backend.domain.model.user.User;
import com.ecommerce.ecommerce_backend.infrastructure.adapter.web.UserRepositoryAdapter;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.UserEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper.UserEntityMapper;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.repository.UserJpaRepository;

@ExtendWith(MockitoExtension.class)
class UserRepositoryAdapterTest {
    
    @Mock
    private UserJpaRepository jpaRepository;
    
    @Mock
    private UserEntityMapper mapper;
    
    @InjectMocks
    private UserRepositoryAdapter repositoryAdapter;
    
    @Test
    void testSave_ShouldSaveAndReturnUser() {
        User user = User.builder()
            .firstName("Ahmed")
            .lastName("Mohamed")
            .email("ahmed@example.com")
            .password("Password123!")
            .roles(Set.of(Role.USER))
            .build();
        
        UserEntity userEntity = new UserEntity();
        userEntity.setId(UUID.randomUUID());
        userEntity.setFirstName("Ahmed");
        userEntity.setLastName("Mohamed");
        userEntity.setEmail("ahmed@example.com");
        
        when(mapper.toEntity(any(User.class))).thenReturn(userEntity);
        when(jpaRepository.save(any(UserEntity.class))).thenReturn(userEntity);
        when(mapper.toDomain(any(UserEntity.class))).thenReturn(user);
        
        User savedUser = repositoryAdapter.save(user);
        
        assertNotNull(savedUser);
        verify(jpaRepository).save(any(UserEntity.class));
    }
    
    @Test
    void testFindById_WhenUserExists_ShouldReturnUser() {
        UUID userId = UUID.randomUUID();
        
        UserEntity userEntity = new UserEntity();
        userEntity.setId(userId);
        userEntity.setEmail("ahmed@example.com");
        
        User user = User.builder()
            .id(userId)
            .firstName("Ahmed")
            .lastName("Mohamed")
            .email("ahmed@example.com")
            .password("Password123!")
            .roles(Set.of(Role.USER))
            .build();
        
        when(jpaRepository.findById(any(UUID.class))).thenReturn(Optional.of(userEntity));
        when(mapper.toDomain(any(UserEntity.class))).thenReturn(user);
        
        Optional<User> result = repositoryAdapter.findById(userId);
        
        assertTrue(result.isPresent());
        assertEquals(userId, result.get().getId());
    }
    
    @Test
    void testFindById_WhenUserNotExists_ShouldReturnEmpty() {
        UUID userId = UUID.randomUUID();
        
        when(jpaRepository.findById(any(UUID.class))).thenReturn(Optional.empty());
        
        Optional<User> result = repositoryAdapter.findById(userId);
        
        assertFalse(result.isPresent());
    }
    
    @Test
    void testFindByEmail_WhenUserExists_ShouldReturnUser() {
        String email = "ahmed@example.com";
        
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(email);
        
        User user = User.builder()
            .firstName("Ahmed")
            .lastName("Mohamed")
            .email(email)
            .password("Password123!")
            .roles(Set.of(Role.USER))
            .build();
        
        when(jpaRepository.findByEmail(any(String.class))).thenReturn(Optional.of(userEntity));
        when(mapper.toDomain(any(UserEntity.class))).thenReturn(user);
        
        Optional<User> result = repositoryAdapter.findByEmail(email);
        
        assertTrue(result.isPresent());
        assertEquals(email, result.get().getEmail());
    }
    
    @Test
    void testExistsByEmail_WhenExists_ShouldReturnTrue() {
        String email = "ahmed@example.com";
        
        when(jpaRepository.existsByEmail(any(String.class))).thenReturn(true);
        
        boolean result = repositoryAdapter.existsByEmail(email);
        
        assertTrue(result);
    }
    
    @Test
    void testExistsByEmail_WhenNotExists_ShouldReturnFalse() {
        String email = "notfound@example.com";
        
        when(jpaRepository.existsByEmail(any(String.class))).thenReturn(false);
        
        boolean result = repositoryAdapter.existsByEmail(email);
        
        assertFalse(result);
    }
    
    @Test
    void testDelete_ShouldCallRepository() {
        UUID userId = UUID.randomUUID();
        
        repositoryAdapter.delete(userId);
        
        verify(jpaRepository).deleteById(userId);
    }
}