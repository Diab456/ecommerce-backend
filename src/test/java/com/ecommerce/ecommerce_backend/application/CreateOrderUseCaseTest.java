package com.ecommerce.ecommerce_backend.application;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.ecommerce.ecommerce_backend.application.usecase.order.CreateOrderUseCase;
import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderItem;
import com.ecommerce.ecommerce_backend.domain.model.order.ShippingAddress;

class CreateOrderUseCaseTest {
    
    private final CreateOrderUseCase createOrderUseCase = new CreateOrderUseCase();
    
    @Test
    void testExecute_WithValidData_ShouldCreateOrder() {
        UUID userId = UUID.randomUUID();
        
        OrderItem item = OrderItem.builder()
            .productId(UUID.randomUUID())
            .productName("Laptop")
            .unitPrice(new BigDecimal("1500.00"))
            .quantity(1)
            .build();
        
        ShippingAddress address = ShippingAddress.of(
            "123 Main St",
            "Cairo",
            "Cairo",
            "12345",
            "Egypt",
            "01234567890"
        );
        
        Order order = createOrderUseCase.execute(
            userId,
            List.of(item),
            address,
            new BigDecimal("50.00"),
            new BigDecimal("150.00")
        );
        
        assertNotNull(order);
        assertEquals(userId, order.getUserId());
        assertEquals(1, order.getOrderItems().size());
        assertNotNull(order.getShippingAddress());
    }
    
    @Test
    void testExecute_WithNullUserId_ShouldThrowException() {
        OrderItem item = OrderItem.builder()
            .productId(UUID.randomUUID())
            .productName("Laptop")
            .unitPrice(new BigDecimal("1500.00"))
            .quantity(1)
            .build();
        
        ShippingAddress address = ShippingAddress.of(
            "123 Main St",
            "Cairo",
            "Cairo",
            "12345",
            "Egypt",
            "01234567890"
        );
        
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            createOrderUseCase.execute(
                null,
                List.of(item),
                address,
                new BigDecimal("50.00"),
                new BigDecimal("150.00")
            );
        });
        assertNotNull(exception);
    }
    
    @Test
    void testExecute_WithEmptyItems_ShouldThrowException() {
        UUID userId = UUID.randomUUID();
        
        ShippingAddress address = ShippingAddress.of(
            "123 Main St",
            "Cairo",
            "Cairo",
            "12345",
            "Egypt",
            "01234567890"
        );
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            createOrderUseCase.execute(
                userId,
                List.of(),
                address,
                new BigDecimal("50.00"),
                new BigDecimal("150.00")
            );
        });
        assertNotNull(exception);
    }
    
    @Test
    void testExecute_OrderShouldHaveOrderNumber() {
        UUID userId = UUID.randomUUID();
        
        OrderItem item = OrderItem.builder()
            .productId(UUID.randomUUID())
            .productName("Laptop")
            .unitPrice(new BigDecimal("1500.00"))
            .quantity(1)
            .build();
        
        ShippingAddress address = ShippingAddress.of(
            "123 Main St",
            "Cairo",
            "Cairo",
            "12345",
            "Egypt",
            "01234567890"
        );
        
        Order order = createOrderUseCase.execute(
            userId,
            List.of(item),
            address,
            new BigDecimal("50.00"),
            new BigDecimal("150.00")
        );
        
        assertNotNull(order.getOrderNumber());
        assertTrue(order.getOrderNumber().startsWith("ORD-"));
    }
}