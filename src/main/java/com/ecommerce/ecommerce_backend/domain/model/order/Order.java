package com.ecommerce.ecommerce_backend.domain.model.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Order {
    
    private UUID id;
    private String orderNumber;
    private UUID userId;
    private List<OrderItem> orderItems;
    private BigDecimal subtotal;
    private BigDecimal shippingCost;
    private BigDecimal tax;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private ShippingAddress shippingAddress;
    private String paymentMethod;
    private UUID paymentId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime deliveredAt;

    private Order() {}

    // =======================
    // Builder Pattern
    // =======================
    public static class Builder {
        private UUID id;
        private String orderNumber;
        private UUID userId;
        private List<OrderItem> orderItems;
        // ✅ حذف subtotal لأنه يُحسب تلقائياً
        private BigDecimal shippingCost;
        private BigDecimal tax;
        // ✅ حذف totalAmount لأنه يُحسب تلقائياً
        private OrderStatus status;
        private ShippingAddress shippingAddress;
        private String paymentMethod;
        private UUID paymentId;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime deliveredAt;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder orderNumber(String orderNumber) {
            this.orderNumber = orderNumber;
            return this;
        }

        public Builder userId(UUID userId) {
            this.userId = userId;
            return this;
        }

        public Builder orderItems(List<OrderItem> orderItems) {
            this.orderItems = orderItems;
            return this;
        }

        public Builder shippingCost(BigDecimal shippingCost) {
            this.shippingCost = shippingCost;
            return this;
        }

        public Builder tax(BigDecimal tax) {
            this.tax = tax;
            return this;
        }

        public Builder status(OrderStatus status) {
            this.status = status;
            return this;
        }

        public Builder shippingAddress(ShippingAddress shippingAddress) {
            this.shippingAddress = shippingAddress;
            return this;
        }

        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = paymentMethod;
            return this;
        }

        public Builder paymentId(UUID paymentId) {
            this.paymentId = paymentId;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public Builder deliveredAt(LocalDateTime deliveredAt) {
            this.deliveredAt = deliveredAt;
            return this;
        }

        public Order build() {
            Order order = new Order();
            
            // ✅ حل مشكلة Ternary Trap باستخدام Objects
            order.id = Objects.requireNonNullElseGet(this.id, UUID::randomUUID);
            
            // ✅ توليد Order Number بشكل واضح
            if (this.orderNumber == null) {
                order.orderNumber = "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            } else {
                order.orderNumber = this.orderNumber;
            }
            
            order.userId = this.userId;
            order.orderItems = Objects.requireNonNullElseGet(this.orderItems, ArrayList::new);
            order.shippingCost = Objects.requireNonNullElse(this.shippingCost, BigDecimal.ZERO);
            order.tax = Objects.requireNonNullElse(this.tax, BigDecimal.ZERO);
            order.status = Objects.requireNonNullElse(this.status, OrderStatus.PENDING);
            order.shippingAddress = this.shippingAddress;
            order.paymentMethod = this.paymentMethod;
            order.paymentId = this.paymentId;
            order.createdAt = Objects.requireNonNullElseGet(this.createdAt, LocalDateTime::now);
            order.updatedAt = Objects.requireNonNullElseGet(this.updatedAt, LocalDateTime::now);
            order.deliveredAt = this.deliveredAt;

            // ✅ حساب المبالغ تلقائياً (subtotal + totalAmount)
            order.calculateAmounts();
            
            order.validate();
            return order;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    // =======================
    // Domain Validation
    // =======================
    private void validate() {
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (orderItems == null || orderItems.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }
        if (shippingAddress == null) {
            throw new IllegalArgumentException("Shipping address cannot be null");
        }
        if (totalAmount == null || totalAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Total amount must be greater than zero");
        }
    }

    // =======================
    // Domain Behavior
    // =======================
    private void calculateAmounts() {
        // ✅ حساب المجموع الفرعي من العناصر
        this.subtotal = this.orderItems.stream()
            .map(OrderItem::getTotalPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // ✅ حساب الإجمالي النهائي
        this.totalAmount = this.subtotal
            .add(this.shippingCost)
            .add(this.tax);
    }

    public void confirm() {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Only pending orders can be confirmed");
        }
        this.status = OrderStatus.CONFIRMED;
        this.updatedAt = LocalDateTime.now();
    }

    public void process() {
        if (this.status != OrderStatus.CONFIRMED) {
            throw new IllegalStateException("Only confirmed orders can be processed");
        }
        this.status = OrderStatus.PROCESSING;
        this.updatedAt = LocalDateTime.now();
    }

    public void ship() {
        if (this.status != OrderStatus.PROCESSING) {
            throw new IllegalStateException("Only processing orders can be shipped");
        }
        this.status = OrderStatus.SHIPPED;
        this.updatedAt = LocalDateTime.now();
    }

    public void deliver() {
        if (this.status != OrderStatus.SHIPPED) {
            throw new IllegalStateException("Only shipped orders can be delivered");
        }
        this.status = OrderStatus.DELIVERED;
        this.deliveredAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public void cancel() {
        if (this.status == OrderStatus.DELIVERED) {
            throw new IllegalStateException("Delivered orders cannot be cancelled");
        }
        if (this.status == OrderStatus.SHIPPED) {
            throw new IllegalStateException("Shipped orders cannot be cancelled");
        }
        this.status = OrderStatus.CANCELLED;
        this.updatedAt = LocalDateTime.now();
    }

    public void refund() {
        if (this.status != OrderStatus.DELIVERED && this.status != OrderStatus.CANCELLED) {
            throw new IllegalStateException("Only delivered or cancelled orders can be refunded");
        }
        this.status = OrderStatus.REFUNDED;
        this.updatedAt = LocalDateTime.now();
    }

    public void addItem(OrderItem item) {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot add items to non-pending orders");
        }
        this.orderItems.add(item);
        calculateAmounts();
        this.updatedAt = LocalDateTime.now();
    }

    public void removeItem(UUID itemId) {
        if (this.status != OrderStatus.PENDING) {
            throw new IllegalStateException("Cannot remove items from non-pending orders");
        }
        this.orderItems.removeIf(item -> item.getId().equals(itemId));
        
        if (this.orderItems.isEmpty()) {
            throw new IllegalStateException("Order must have at least one item");
        }
        
        calculateAmounts();
        this.updatedAt = LocalDateTime.now();
    }

    public boolean canBeCancelled() {
        return this.status == OrderStatus.PENDING || this.status == OrderStatus.CONFIRMED;
    }

    public boolean isDelivered() {
        return this.status == OrderStatus.DELIVERED;
    }

    public int getTotalItemsCount() {
        return this.orderItems.stream()
            .mapToInt(OrderItem::getQuantity)
            .sum();
    }

    // =======================
    // Getters
    // =======================
    public UUID getId() {
        return id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public UUID getUserId() {
        return userId;
    }

    public List<OrderItem> getOrderItems() {
        return new ArrayList<>(orderItems); // Defensive copy
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getShippingCost() {
        return shippingCost;
    }

    public BigDecimal getTax() {
        return tax;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public ShippingAddress getShippingAddress() {
        return shippingAddress;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public UUID getPaymentId() {
        return paymentId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return Objects.equals(id, order.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderNumber='" + orderNumber + '\'' +
                ", status=" + status +
                ", totalAmount=" + totalAmount +
                ", itemsCount=" + orderItems.size() +
                '}';
    }
}