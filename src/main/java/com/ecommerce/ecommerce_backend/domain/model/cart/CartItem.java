package com.ecommerce.ecommerce_backend.domain.model.cart;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public class CartItem {
    
    private UUID id;
    private UUID cartId;
    private UUID productId;
    private String productName;
    private String productImage;
    private BigDecimal unitPrice;
    private int quantity;
    private BigDecimal totalPrice;
    private LocalDateTime addedAt;
    private LocalDateTime updatedAt;

    private CartItem() {}

    // =======================
    // Builder Pattern
    // =======================
    public static class Builder {
        private UUID id;
        private UUID cartId;
        private UUID productId;
        private String productName;
        private String productImage;
        private BigDecimal unitPrice;
        private Integer quantity;
        // ✅ totalPrice سيُحسب تلقائياً (لا نضعه في Builder)
        private LocalDateTime addedAt;
        private LocalDateTime updatedAt;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder cartId(UUID cartId) {
            this.cartId = cartId;
            return this;
        }

        public Builder productId(UUID productId) {
            this.productId = productId;
            return this;
        }

        public Builder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public Builder productImage(String productImage) {
            this.productImage = productImage;
            return this;
        }

        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }

        public Builder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public Builder addedAt(LocalDateTime addedAt) {
            this.addedAt = addedAt;
            return this;
        }

        public Builder updatedAt(LocalDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public CartItem build() {
            CartItem item = new CartItem();
            
            // ✅ تجنب Ternary Trap
            item.id = Objects.requireNonNullElseGet(this.id, UUID::randomUUID);
            item.cartId = this.cartId;
            item.productId = this.productId;
            item.productName = this.productName;
            item.productImage = this.productImage;
            item.unitPrice = this.unitPrice;
            item.quantity = Objects.requireNonNullElse(this.quantity, 1);
            item.addedAt = Objects.requireNonNullElseGet(this.addedAt, LocalDateTime::now);
            item.updatedAt = Objects.requireNonNullElseGet(this.updatedAt, LocalDateTime::now);
            
            // ✅ حساب السعر الإجمالي تلقائياً
            item.calculateTotalPrice();
            
            item.validate();
            return item;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    // =======================
    // Domain Validation
    // =======================
    private void validate() {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        if (productName == null || productName.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Unit price must be greater than zero");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (quantity > 100) {
            throw new IllegalArgumentException("Quantity cannot exceed 100 items");
        }
    }

    // =======================
    // Domain Behavior
    // =======================
    private void calculateTotalPrice() {
        this.totalPrice = this.unitPrice.multiply(BigDecimal.valueOf(this.quantity));
    }

    public void updateQuantity(int newQuantity) {
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (newQuantity > 100) {
            throw new IllegalArgumentException("Quantity cannot exceed 100 items");
        }
        this.quantity = newQuantity;
        calculateTotalPrice();
        this.updatedAt = LocalDateTime.now();
    }

    public void increaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        int newQuantity = this.quantity + amount;
        if (newQuantity > 100) {
            throw new IllegalArgumentException("Total quantity cannot exceed 100 items");
        }
        this.quantity = newQuantity;
        calculateTotalPrice();
        this.updatedAt = LocalDateTime.now();
    }

    public void decreaseQuantity(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        int newQuantity = this.quantity - amount;
        if (newQuantity <= 0) {
            throw new IllegalArgumentException("Quantity must remain positive. Use remove instead.");
        }
        this.quantity = newQuantity;
        calculateTotalPrice();
        this.updatedAt = LocalDateTime.now();
    }

    public void updatePrice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        this.unitPrice = newPrice;
        calculateTotalPrice();
        this.updatedAt = LocalDateTime.now();
    }

    // =======================
    // Getters
    // =======================
    public UUID getId() {
        return id;
    }

    public UUID getCartId() {
        return cartId;
    }

    public UUID getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public String getProductImage() {
        return productImage;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public LocalDateTime getAddedAt() {
        return addedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CartItem cartItem = (CartItem) o;
        return Objects.equals(id, cartItem.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "CartItem{" +
                "productName='" + productName + '\'' +
                ", quantity=" + quantity +
                ", totalPrice=" + totalPrice +
                '}';
    }
}