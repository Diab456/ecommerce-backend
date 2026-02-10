package com.ecommerce.ecommerce_backend.application.port.out;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepositoryPort {
    
    Order save(Order order);
    
    Optional<Order> findById(UUID orderId);
    
    Optional<Order> findByOrderNumber(String orderNumber);
    
    List<Order> findByUserId(UUID userId);
    
    List<Order> findByStatus(OrderStatus status);
    
    List<Order> findAll(int page, int size);
    
    void delete(UUID orderId);
}