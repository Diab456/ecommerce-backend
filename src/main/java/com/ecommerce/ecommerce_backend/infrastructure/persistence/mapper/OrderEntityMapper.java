package com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;
import com.ecommerce.ecommerce_backend.domain.model.order.ShippingAddress;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.OrderEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.OrderItemEntity;

@Component
public class OrderEntityMapper {
    
    public OrderEntity toEntity(Order order) {
        if (order == null) {
            return null;
        }
        
        OrderEntity entity = new OrderEntity();
        entity.setId(order.getId());
        entity.setOrderNumber(order.getOrderNumber());
        entity.setUserId(order.getUserId());
        entity.setSubtotal(order.getSubtotal());
        entity.setShippingCost(order.getShippingCost());
        entity.setTax(order.getTax());
        entity.setTotalAmount(order.getTotalAmount());
        entity.setStatus(order.getStatus().name());
        entity.setPaymentId(order.getPaymentId());
        entity.setCreatedAt(order.getCreatedAt());
        entity.setUpdatedAt(order.getUpdatedAt());
        entity.setDeliveredAt(order.getDeliveredAt());
        
        // Shipping Address
        ShippingAddress address = order.getShippingAddress();
        if (address != null) {
            entity.setStreet(address.getStreet());
            entity.setCity(address.getCity());
            entity.setState(address.getState());
            entity.setZipCode(address.getZipCode());
            entity.setCountry(address.getCountry());
            entity.setPhoneNumber(address.getPhoneNumber());
        }
        
        // تحويل OrderItems وربطها
        List<OrderItemEntity> itemEntities = order.getOrderItems().stream()
            .map(item -> {
                OrderItemEntity itemEntity = new OrderItemEntity();
                itemEntity.setId(item.getId());
                itemEntity.setOrder(entity);
                itemEntity.setProductId(item.getProductId());
                itemEntity.setProductName(item.getProductName());
                itemEntity.setUnitPrice(item.getUnitPrice());
                itemEntity.setQuantity(item.getQuantity());
                itemEntity.setTotalPrice(item.getTotalPrice());
                return itemEntity;
            })
            .collect(Collectors.toList());
        
        entity.setOrderItems(itemEntities);
        
        return entity;
    }
    
    public Order toDomain(OrderEntity entity) {
        if (entity == null) {
            return null;
        }
        
        ShippingAddress address = ShippingAddress.of(
            entity.getStreet(),
            entity.getCity(),
            entity.getState(),
            entity.getZipCode(),
            entity.getCountry(),
            entity.getPhoneNumber()
        );
        
        // ✅ تحويل OrderItems - استخدام ArrayList بدل List.of()
        List<OrderItem> orderItems = entity.getOrderItems() != null && !entity.getOrderItems().isEmpty()
            ? entity.getOrderItems().stream()
                .map(this::mapOrderItemToDomain)
                .collect(Collectors.toList())
            : new ArrayList<>();  // ✅ بدل List.of()
        
        return Order.builder()
            .id(entity.getId())
            .orderNumber(entity.getOrderNumber())
            .userId(entity.getUserId())
            .orderItems(orderItems)
            .shippingCost(entity.getShippingCost())
            .tax(entity.getTax())
            .status(OrderStatus.valueOf(entity.getStatus()))
            .shippingAddress(address)
            .paymentId(entity.getPaymentId())
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .deliveredAt(entity.getDeliveredAt())
            .build();
    }
    
    private OrderItem mapOrderItemToDomain(OrderItemEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return OrderItem.builder()
            .id(entity.getId())
            .productId(entity.getProductId())
            .productName(entity.getProductName())
            .unitPrice(entity.getUnitPrice())
            .quantity(entity.getQuantity())
            .totalPrice(entity.getTotalPrice())
            .build();
    }
}