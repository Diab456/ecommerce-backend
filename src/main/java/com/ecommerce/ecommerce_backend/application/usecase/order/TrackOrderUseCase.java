package com.ecommerce.ecommerce_backend.application.usecase.order;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;

import java.util.Objects;
import java.util.UUID;

public class TrackOrderUseCase {
    
    public Order execute(UUID orderId) {
        Objects.requireNonNull(orderId, "Order ID cannot be null");
        
        return Order.builder()
            .id(orderId)
            .build();
    }
}