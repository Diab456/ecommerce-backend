package com.ecommerce.ecommerce_backend.application.port.in;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.ShippingAddress;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface OrderServicePort {
    
    Order createOrder(UUID userId, List<OrderItem> items, ShippingAddress shippingAddress,
                     BigDecimal shippingCost, BigDecimal tax);
    
    Order getOrderById(UUID orderId);
    
    List<Order> getOrdersByUserId(UUID userId);
    
    Order cancelOrder(UUID orderId, UUID userId);
    
    Order trackOrder(UUID orderId);
    
    List<Order> getAllOrders(int page, int size);
}