package com.ecommerce.ecommerce_backend.application.usecase.admin;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ManageOrdersUseCase {
    
    public List<Order> getAllOrders(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
        
        return List.of();
    }
    
    public List<Order> getOrdersByStatus(OrderStatus status) {
        Objects.requireNonNull(status, "Order status cannot be null");
        
        return List.of();
    }
    
    public Order updateOrderStatus(UUID orderId, OrderStatus newStatus) {
        Objects.requireNonNull(orderId, "Order ID cannot be null");
        Objects.requireNonNull(newStatus, "New status cannot be null");
        
        return Order.builder()
            .id(orderId)
            .status(newStatus)
            .build();
    }
}