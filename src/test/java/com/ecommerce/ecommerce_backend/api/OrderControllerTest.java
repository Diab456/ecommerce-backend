package com.ecommerce.ecommerce_backend.api;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

import com.ecommerce.ecommerce_backend.api.order.OrderController;
import com.ecommerce.ecommerce_backend.application.dto.request.order.CreateOrderRequest;
import com.ecommerce.ecommerce_backend.application.port.in.OrderServicePort;
import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;

@ExtendWith(MockitoExtension.class)
class OrderControllerTest {
    
    @Mock
    private OrderServicePort orderService;
    
    @InjectMocks
    private OrderController orderController;
    
    @Test
    void testCreateOrder_WithValidData_ShouldReturnCreated() {
        CreateOrderRequest request = new CreateOrderRequest(
            "123 Main St",
            "Cairo",
            "Cairo",
            "12345",
            "Egypt",
            "01234567890",
            "CREDIT_CARD"
        );
        
        Order mockOrder = Order.builder()
            .userId(UUID.randomUUID())
            .status(OrderStatus.PENDING)
            .build();
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(UUID.randomUUID().toString());
        
        when(orderService.createOrder(any(), any(), any(), any(), any()))
            .thenReturn(mockOrder);
        
        ResponseEntity<?> response = orderController.createOrder(request, authentication);
        
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testGetOrder_WithValidId_ShouldReturnOrder() {
        UUID orderId = UUID.randomUUID();
        
        Order mockOrder = Order.builder()
            .id(orderId)
            .userId(UUID.randomUUID())
            .status(OrderStatus.PENDING)
            .build();
        
        when(orderService.getOrderById(any(UUID.class)))
            .thenReturn(mockOrder);
        
        ResponseEntity<?> response = orderController.getOrder(orderId);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testGetUserOrders_ShouldReturnOrderList() {
        Order mockOrder = Order.builder()
            .userId(UUID.randomUUID())
            .status(OrderStatus.PENDING)
            .build();
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(UUID.randomUUID().toString());
        
        when(orderService.getOrdersByUserId(any(UUID.class)))
            .thenReturn(List.of(mockOrder));
        
        ResponseEntity<?> response = orderController.getOrders(authentication);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testCancelOrder_WithValidId_ShouldReturnCancelledOrder() {
        UUID orderId = UUID.randomUUID();
        
        Order mockOrder = Order.builder()
            .id(orderId)
            .userId(UUID.randomUUID())
            .status(OrderStatus.CANCELLED)
            .build();
        
        Authentication authentication = mock(Authentication.class);
        when(authentication.getName()).thenReturn(UUID.randomUUID().toString());
        
        when(orderService.cancelOrder(any(UUID.class), any(UUID.class)))
            .thenReturn(mockOrder);
        
        ResponseEntity<?> response = orderController.cancelOrder(orderId, authentication);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
}