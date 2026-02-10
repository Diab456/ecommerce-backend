package com.ecommerce.ecommerce_backend.domain.model.cart;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

public class Cart {
    
    private UUID id;
    private UUID userId;
    private List<CartItem> items;
    private BigDecimal totalAmount;
    private int totalItems;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime expiresAt;

    private Cart() {}


    public static class Builder {
        private UUID id;
        private UUID userId;
        private List<CartItem> items;

        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private LocalDateTime expiresAt;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder userId(UUID userId) {
            this.userId = userId;
            return this;
        }

        public Builder items(List<CartItem> items) {
            this.items = items;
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

        public Builder expiresAt(LocalDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        public Cart build() {
            Cart cart = new Cart();
            
            // ✅ تجنب Ternary Trap
            cart.id = Objects.requireNonNullElseGet(this.id, UUID::randomUUID);
            cart.userId = this.userId;
            cart.items = Objects.requireNonNullElseGet(this.items, ArrayList::new);
            cart.createdAt = Objects.requireNonNullElseGet(this.createdAt, LocalDateTime::now);
            cart.updatedAt = Objects.requireNonNullElseGet(this.updatedAt, LocalDateTime::now);
            
            // ✅ تعيين تاريخ انتهاء الصلاحية (30 يوم)
            if (this.expiresAt == null) {
                cart.expiresAt = LocalDateTime.now().plusDays(30);
            } else {
                cart.expiresAt = this.expiresAt;
            }
            
            // ✅ حساب المبالغ تلقائياً
            cart.calculateTotals();
            
            cart.validate();
            return cart;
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
    }


    private void calculateTotals() {
        if (this.items == null || this.items.isEmpty()) {
            this.totalAmount = BigDecimal.ZERO;
            this.totalItems = 0;
            return;
        }

        // حساب المجموع الكلي
        this.totalAmount = this.items.stream()
            .map(CartItem::getTotalPrice)
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // حساب عدد العناصر
        this.totalItems = this.items.stream()
            .mapToInt(CartItem::getQuantity)
            .sum();
    }

    public void addItem(CartItem item) {
        if (isExpired()) {
            throw new IllegalStateException("Cannot add items to expired cart");
        }

        // ✅ التحقق من وجود المنتج مسبقاً
        Optional<CartItem> existingItem = findItemByProductId(item.getProductId());
        
        if (existingItem.isPresent()) {
            // زيادة الكمية بدلاً من إضافة عنصر جديد
            existingItem.get().increaseQuantity(item.getQuantity());
        } else {
            // إضافة عنصر جديد
            this.items.add(item);
        }

        calculateTotals();
        this.updatedAt = LocalDateTime.now();
    }

    public void removeItem(UUID itemId) {
        if (isExpired()) {
            throw new IllegalStateException("Cannot remove items from expired cart");
        }

        boolean removed = this.items.removeIf(item -> item.getId().equals(itemId));
        
        if (!removed) {
            throw new IllegalArgumentException("Item not found in cart");
        }

        calculateTotals();
        this.updatedAt = LocalDateTime.now();
    }

    public void updateItemQuantity(UUID itemId, int newQuantity) {
        if (isExpired()) {
            throw new IllegalStateException("Cannot update expired cart");
        }

        CartItem item = findItemById(itemId)
            .orElseThrow(() -> new IllegalArgumentException("Item not found in cart"));

        item.updateQuantity(newQuantity);
        calculateTotals();
        this.updatedAt = LocalDateTime.now();
    }

    public void clear() {
        this.items.clear();
        calculateTotals();
        this.updatedAt = LocalDateTime.now();
    }

    public void refreshExpiration() {
        this.expiresAt = LocalDateTime.now().plusDays(30);
        this.updatedAt = LocalDateTime.now();
    }

    public boolean isEmpty() {
        return this.items.isEmpty();
    }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(this.expiresAt);
    }

    public boolean hasItem(UUID productId) {
        return findItemByProductId(productId).isPresent();
    }

    public int getItemCount() {
        return this.items.size();
    }

    private Optional<CartItem> findItemById(UUID itemId) {
        return this.items.stream()
            .filter(item -> item.getId().equals(itemId))
            .findFirst();
    }

    private Optional<CartItem> findItemByProductId(UUID productId) {
        return this.items.stream()
            .filter(item -> item.getProductId().equals(productId))
            .findFirst();
    }


    public UUID getId() {
        return id;
    }

    public UUID getUserId() {
        return userId;
    }

    public List<CartItem> getItems() {
        return new ArrayList<>(items); // Defensive copy
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public int getTotalItems() {
        return totalItems;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cart cart = (Cart) o;
        return Objects.equals(id, cart.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Cart{" +
                "userId=" + userId +
                ", itemsCount=" + items.size() +
                ", totalAmount=" + totalAmount +
                ", totalItems=" + totalItems +
                '}';
    }
}