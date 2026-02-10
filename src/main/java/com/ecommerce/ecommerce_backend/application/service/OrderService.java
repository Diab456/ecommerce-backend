package com.ecommerce.ecommerce_backend.application.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce_backend.application.port.in.OrderServicePort;
import com.ecommerce.ecommerce_backend.application.port.out.OrderRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.ShippingAddress;

@Service
public class OrderService implements OrderServicePort {
    
    private final OrderRepositoryPort orderRepository;
    
    public OrderService(OrderRepositoryPort orderRepository) {
        this.orderRepository = orderRepository;
    }
    
    @Override
    public Order createOrder(UUID userId, List<OrderItem> items, ShippingAddress shippingAddress,
                            BigDecimal shippingCost, BigDecimal tax) {
        Order order = Order.builder()
            .userId(userId)
            .orderItems(items)
            .shippingAddress(shippingAddress)
            .shippingCost(shippingCost)
            .tax(tax)
            .build();
        
        return orderRepository.save(order);
    }
    
    @Override
    public Order getOrderById(UUID orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
    }
    
    @Override
    public List<Order> getOrdersByUserId(UUID userId) {
        return orderRepository.findByUserId(userId);
    }
    
    @Override
    public Order cancelOrder(UUID orderId, UUID userId) {
        Order order = getOrderById(orderId);
        order.cancel();
        return orderRepository.save(order);
    }
    
    @Override
    public Order trackOrder(UUID orderId) {
        return getOrderById(orderId);
    }
    
    @Override
    public List<Order> getAllOrders(int page, int size) {
        return orderRepository.findAll(page, size);
    }
}