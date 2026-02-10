package com.ecommerce.ecommerce_backend.application.usecase.order;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;

import java.util.Objects;
import java.util.UUID;

public class CancelOrderUseCase {
    
    public Order execute(UUID orderId, UUID userId) {
        Objects.requireNonNull(orderId, "Order ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        
        Order order = Order.builder()
            .id(orderId)
            .userId(userId)
            .build();
        
        order.cancel();
        
        return order;
    }
}