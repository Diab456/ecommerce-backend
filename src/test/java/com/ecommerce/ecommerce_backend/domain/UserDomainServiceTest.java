package com.ecommerce.ecommerce_backend.domain;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.ecommerce.ecommerce_backend.domain.model.user.Role;
import com.ecommerce.ecommerce_backend.domain.model.user.User;
import com.ecommerce.ecommerce_backend.domain.service.UserDomainService;

class UserDomainServiceTest {
    
    private final UserDomainService userDomainService = new UserDomainService();
    
    @Test
    void testCanBePromotedToAdmin_WhenUserIsActive_ShouldReturnTrue() {
        User user = User.builder()
            .firstName("Ahmed")
            .lastName("Mohamed")
            .email("ahmed@example.com")
            .password("Password123!")
            .roles(Set.of(Role.USER))
            .build();
        
        user.activate();
        
        boolean result = userDomainService.canBePromotedToAdmin(user);
        
        assertTrue(result);
    }
    
    @Test
    void testPasswordsMatch_WhenPasswordsAreEqual_ShouldReturnTrue() {
        boolean result = userDomainService.passwordsMatch("Password123!", "Password123!");
        
        assertTrue(result);
    }
    
    @Test
    void testIsPasswordStrong_WhenPasswordIsStrong_ShouldReturnTrue() {
        boolean result = userDomainService.isPasswordStrong("Password123!");
        
        assertTrue(result);
    }
    
    @Test
    void testIsPasswordStrong_WhenPasswordIsTooShort_ShouldReturnFalse() {
        boolean result = userDomainService.isPasswordStrong("Pass1!");
        
        assertFalse(result);
    }
    
    @Test
    void testIsEmailValidForRegistration_WhenEmailIsValid_ShouldReturnTrue() {
        boolean result = userDomainService.isEmailValidForRegistration("user@example.com");
        
        assertTrue(result);
    }
    
    @Test
    void testCalculateLoyaltyPoints_ForRegularUser_ShouldReturnBasePoints() {
        User user = User.builder()
            .firstName("Ahmed")
            .lastName("Mohamed")
            .email("ahmed@example.com")
            .password("Password123!")
            .roles(Set.of(Role.USER))
            .build();
        
        int points = userDomainService.calculateLoyaltyPoints(user, 100.0);
        
        assertEquals(100, points);
    }
}