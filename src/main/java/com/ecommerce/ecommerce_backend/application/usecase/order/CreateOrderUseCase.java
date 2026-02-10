package com.ecommerce.ecommerce_backend.application.usecase.order;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.ShippingAddress;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class CreateOrderUseCase {
    
    public Order execute(UUID userId, List<OrderItem> items, ShippingAddress shippingAddress,
                        BigDecimal shippingCost, BigDecimal tax) {
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(items, "Order items cannot be null");
        Objects.requireNonNull(shippingAddress, "Shipping address cannot be null");
        
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
        
        return Order.builder()
            .userId(userId)
            .orderItems(items)
            .shippingAddress(shippingAddress)
            .shippingCost(shippingCost)
            .tax(tax)
            .build();
    }
}