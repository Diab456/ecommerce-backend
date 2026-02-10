package com.ecommerce.ecommerce_backend.application.usecase.order;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class GetOrdersUseCase {
    
    public List<Order> execute(UUID userId) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        
        return List.of();
    }
}