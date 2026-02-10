package com.ecommerce.ecommerce_backend.api.admin;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.dto.response.order.OrderResponse;
import com.ecommerce.ecommerce_backend.application.port.in.OrderServicePort;
import com.ecommerce.ecommerce_backend.domain.model.order.Order;

@RestController
@RequestMapping("/api/admin/orders")
@PreAuthorize("hasRole('ADMIN')")
public class AdminOrderController {
    
    private final OrderServicePort orderService;
    
    public AdminOrderController(OrderServicePort orderService) {
        this.orderService = orderService;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getAllOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<Order> orders = orderService.getAllOrders(page, size);
        
        List<OrderResponse> response = orders.stream()
            .map(this::toOrderResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Orders retrieved successfully", response));
    }
    
    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder(@PathVariable UUID orderId) {
        Order order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(ApiResponse.success("Order retrieved successfully", toOrderResponse(order)));
    }
    
    @PutMapping("/{orderId}/confirm")
    public ResponseEntity<ApiResponse<OrderResponse>> confirmOrder(@PathVariable UUID orderId) {
        Order order = orderService.getOrderById(orderId);
        order.confirm();
        
        return ResponseEntity.ok(ApiResponse.success("Order confirmed successfully", toOrderResponse(order)));
    }
    
    @PutMapping("/{orderId}/process")
    public ResponseEntity<ApiResponse<OrderResponse>> processOrder(@PathVariable UUID orderId) {
        Order order = orderService.getOrderById(orderId);
        order.process();
        
        return ResponseEntity.ok(ApiResponse.success("Order processing started", toOrderResponse(order)));
    }
    
    @PutMapping("/{orderId}/ship")
    public ResponseEntity<ApiResponse<OrderResponse>> shipOrder(@PathVariable UUID orderId) {
        Order order = orderService.getOrderById(orderId);
        order.ship();
        
        return ResponseEntity.ok(ApiResponse.success("Order shipped successfully", toOrderResponse(order)));
    }
    
    @PutMapping("/{orderId}/deliver")
    public ResponseEntity<ApiResponse<OrderResponse>> deliverOrder(@PathVariable UUID orderId) {
        Order order = orderService.getOrderById(orderId);
        order.deliver();
        
        return ResponseEntity.ok(ApiResponse.success("Order delivered successfully", toOrderResponse(order)));
    }
    
    private OrderResponse toOrderResponse(Order order) {
        return new OrderResponse(
            order.getId(),
            order.getOrderNumber(),
            order.getUserId(),
            order.getOrderItems().stream()
                .map(item -> new OrderResponse.OrderItemResponse(
                    item.getId(),
                    item.getProductId(),
                    item.getProductName(),
                    item.getUnitPrice(),
                    item.getQuantity(),
                    item.getTotalPrice()
                ))
                .collect(Collectors.toList()),
            order.getSubtotal(),
            order.getShippingCost(),
            order.getTax(),
            order.getTotalAmount(),
            order.getStatus().name(),
            new OrderResponse.ShippingAddressResponse(
                order.getShippingAddress().getStreet(),
                order.getShippingAddress().getCity(),
                order.getShippingAddress().getState(),
                order.getShippingAddress().getZipCode(),
                order.getShippingAddress().getCountry(),
                order.getShippingAddress().getPhoneNumber()
            ),
            order.getPaymentMethod(),
            order.getCreatedAt(),
            order.getUpdatedAt()
        );
    }
}