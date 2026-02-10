package com.ecommerce.ecommerce_backend.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;
import com.ecommerce.ecommerce_backend.domain.service.OrderDomainService;

class OrderDomainServiceTest {
    
    private final OrderDomainService orderDomainService = new OrderDomainService();
    
    @Test
    void testCalculateTax_WithValidSubtotal_ShouldReturnCorrectTax() {
        BigDecimal subtotal = new BigDecimal("1000.00");
        BigDecimal tax = orderDomainService.calculateTax(subtotal);
        
        assertEquals(new BigDecimal("150.00"), tax);
    }
    
    @Test
    void testCalculateShippingCost_WhenAboveThreshold_ShouldReturnZero() {
        BigDecimal subtotal = new BigDecimal("600.00");
        BigDecimal shipping = orderDomainService.calculateShippingCost(subtotal);
        
        assertEquals(BigDecimal.ZERO, shipping);
    }
    
    @Test
    void testCalculateShippingCost_WhenBelowThreshold_ShouldReturnStandardCost() {
        BigDecimal subtotal = new BigDecimal("300.00");
        BigDecimal shipping = orderDomainService.calculateShippingCost(subtotal);
        
        assertEquals(new BigDecimal("50"), shipping);
    }
    
    @Test
    void testCanBeCancelled_WhenOrderIsPending_ShouldReturnTrue() {
        Order order = Order.builder()
            .userId(UUID.randomUUID())
            .status(OrderStatus.PENDING)
            .build();
        
        LocalDateTime currentTime = order.getCreatedAt().plusHours(1);
        
        boolean result = orderDomainService.canBeCancelled(order, currentTime);
        
        assertTrue(result);
    }
    
    @Test
    void testCalculateEstimatedDeliveryDays_ForPendingOrder_ShouldReturn7Days() {
        Order order = Order.builder()
            .userId(UUID.randomUUID())
            .status(OrderStatus.PENDING)
            .build();
        
        int days = orderDomainService.calculateEstimatedDeliveryDays(order);
        
        assertEquals(7, days);
    }
}