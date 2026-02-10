package com.ecommerce.ecommerce_backend.domain.service;

import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

public class OrderDomainService {
    
    private static final BigDecimal TAX_RATE = new BigDecimal("0.15");
    private static final BigDecimal FREE_SHIPPING_THRESHOLD = new BigDecimal("500");
    private static final BigDecimal STANDARD_SHIPPING_COST = new BigDecimal("50");
    
    public BigDecimal calculateTax(BigDecimal subtotal) {
        Objects.requireNonNull(subtotal, "Subtotal cannot be null");
        
        if (subtotal.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Subtotal cannot be negative");
        }
        
        return subtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
    }
    
    public BigDecimal calculateShippingCost(BigDecimal subtotal) {
        Objects.requireNonNull(subtotal, "Subtotal cannot be null");
        
        if (subtotal.compareTo(FREE_SHIPPING_THRESHOLD) >= 0) {
            return BigDecimal.ZERO;
        }
        
        return STANDARD_SHIPPING_COST;
    }
    
    public boolean canBeCancelled(Order order, LocalDateTime currentTime) {
        Objects.requireNonNull(order, "Order cannot be null");
        Objects.requireNonNull(currentTime, "Current time cannot be null");
        
        if (order.getStatus() == OrderStatus.DELIVERED || 
            order.getStatus() == OrderStatus.SHIPPED) {
            return false;
        }
        
        long hoursSinceCreation = ChronoUnit.HOURS.between(order.getCreatedAt(), currentTime);
        if (hoursSinceCreation > 24) {
            return false;
        }
        
        return order.canBeCancelled();
    }
    
    public int calculateEstimatedDeliveryDays(Order order) {
        Objects.requireNonNull(order, "Order cannot be null");
        
        return switch (order.getStatus()) {
            case PENDING, CONFIRMED -> 7;
            case PROCESSING -> 5;
            case SHIPPED -> 2;
            case DELIVERED -> 0;
            default -> -1;
        };
    }
    
    public boolean validateOrderItems(List<OrderItem> orderItems, List<Product> products) {
        if (orderItems == null || orderItems.isEmpty()) {
            return false;
        }
        
        if (products == null || products.isEmpty()) {
            return false;
        }
        
        for (OrderItem item : orderItems) {
            Product product = products.stream()
                .filter(p -> p.getId().equals(item.getProductId()))
                .findFirst()
                .orElse(null);
            
            if (product == null || !product.isAvailable() || !product.hasStock(item.getQuantity())) {
                return false;
            }
        }
        
        return true;
    }
    
    public BigDecimal calculateDiscount(Order order, BigDecimal couponDiscount) {
        Objects.requireNonNull(order, "Order cannot be null");
        
        if (couponDiscount == null || couponDiscount.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        if (couponDiscount.compareTo(BigDecimal.ZERO) < 0 || 
            couponDiscount.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        
        return order.getSubtotal()
            .multiply(couponDiscount)
            .divide(new BigDecimal("100"), 2, RoundingMode.HALF_UP);
    }
    
    public boolean isEligibleForRefund(Order order, LocalDateTime currentTime) {
        Objects.requireNonNull(order, "Order cannot be null");
        Objects.requireNonNull(currentTime, "Current time cannot be null");
        
        if (!order.isDelivered()) {
            return false;
        }
        
        long daysSinceDelivery = ChronoUnit.DAYS.between(order.getDeliveredAt(), currentTime);
        
        return daysSinceDelivery <= 30;
    }
}