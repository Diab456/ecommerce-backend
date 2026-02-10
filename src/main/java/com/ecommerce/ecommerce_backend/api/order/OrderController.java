package com.ecommerce.ecommerce_backend.api.order;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.request.order.CreateOrderRequest;
import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.dto.response.order.OrderResponse;
import com.ecommerce.ecommerce_backend.application.port.in.CartServicePort;
import com.ecommerce.ecommerce_backend.application.port.in.OrderServicePort;
import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.ShippingAddress;
import com.ecommerce.ecommerce_backend.infrastructure.config.security.CustomUserDetails;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    
    private final OrderServicePort orderService;
    private final CartServicePort cartService;
    
    public OrderController(OrderServicePort orderService, CartServicePort cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(
            @RequestBody CreateOrderRequest request,
            Authentication authentication) {
        
        UUID userId = extractUserId(authentication);
        
        // ✅ جلب السلة
        Cart cart = cartService.getCart(userId);
        
        // ✅ تحويل CartItems إلى OrderItems
        List<OrderItem> orderItems = cart.getItems().stream()
            .map(cartItem -> OrderItem.builder()
                .productId(cartItem.getProductId())
                .productName(cartItem.getProductName())
                .unitPrice(cartItem.getUnitPrice())
                .quantity(cartItem.getQuantity())
                .build())
            .collect(Collectors.toList());
        
        ShippingAddress address = ShippingAddress.of(
            request.getStreet(),
            request.getCity(),
            request.getState(),
            request.getZipCode(),
            request.getCountry(),
            request.getPhoneNumber()
        );
        
        // ✅ حساب التكاليف
        BigDecimal shippingCost = BigDecimal.valueOf(50.00); // مثال
        BigDecimal tax = cart.getTotalAmount().multiply(BigDecimal.valueOf(0.14)); // 14% ضريبة
        
        Order order = orderService.createOrder(userId, orderItems, address, shippingCost, tax);
        
        // ✅ مسح السلة بعد إنشاء الطلب
        cartService.clearCart(userId);
        
        OrderResponse response = mapToResponse(order);
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success("Order created successfully", response));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder(@PathVariable UUID id) {
        Order order = orderService.getOrderById(id);
        OrderResponse response = mapToResponse(order);
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getOrders(Authentication authentication) {
        UUID userId = extractUserId(authentication);
        List<Order> orders = orderService.getOrdersByUserId(userId);
        List<OrderResponse> responses = orders.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success(responses));
    }
    
    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<OrderResponse>> cancelOrder(
            @PathVariable UUID id,
            Authentication authentication) {
        
        UUID userId = extractUserId(authentication);
        Order order = orderService.cancelOrder(id, userId);
        OrderResponse response = mapToResponse(order);
        
        return ResponseEntity.ok(ApiResponse.success("Order cancelled successfully", response));
    }
    
    @GetMapping("/{id}/track")
    public ResponseEntity<ApiResponse<OrderResponse>> trackOrder(@PathVariable UUID id) {
        Order order = orderService.trackOrder(id);
        OrderResponse response = mapToResponse(order);
        
        return ResponseEntity.ok(ApiResponse.success(response));
    }
    
    private UUID extractUserId(Authentication authentication) {
        Object principal = authentication.getPrincipal();
        
        if (principal instanceof CustomUserDetails customUserDetails) {
            return customUserDetails.getUserId();
        }
        
        if (principal instanceof String stringPrincipal) {
            return UUID.fromString(stringPrincipal);
        }
        
        return UUID.fromString(authentication.getName());
    }
    
    private OrderResponse mapToResponse(Order order) {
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
            mapAddressToResponse(order.getShippingAddress()),
            null,
            order.getCreatedAt(),
            order.getUpdatedAt()
        );
    }
    
    private OrderResponse.ShippingAddressResponse mapAddressToResponse(ShippingAddress address) {
        return new OrderResponse.ShippingAddressResponse(
            address.getStreet(),
            address.getCity(),
            address.getState(),
            address.getZipCode(),
            address.getCountry(),
            address.getPhoneNumber()
        );
    }
}