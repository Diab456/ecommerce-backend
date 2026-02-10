package com.ecommerce.ecommerce_backend.domain.valueobject;

import java.util.Objects;

public final class ProductQuantity {
    
    private static final int MIN_QUANTITY = 0;
    private static final int MAX_QUANTITY = 1000;
    
    private final int value;
    
    private ProductQuantity(int value) {
        this.value = value;
        validate();
    }
    
    public static ProductQuantity of(int quantity) {
        return new ProductQuantity(quantity);
    }
    
    public static ProductQuantity one() {
        return new ProductQuantity(1);
    }
    
    public static ProductQuantity zero() {
        return new ProductQuantity(0);
    }
    
    private void validate() {
        if (value < MIN_QUANTITY) {
            throw new IllegalArgumentException("Quantity cannot be negative");
        }
        
        if (value > MAX_QUANTITY) {
            throw new IllegalArgumentException(
                String.format("Quantity cannot exceed %d", MAX_QUANTITY)
            );
        }
    }
    
    public ProductQuantity add(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        return ProductQuantity.of(this.value + amount);
    }
    
    public ProductQuantity add(ProductQuantity other) {
        return ProductQuantity.of(this.value + other.value);
    }
    
    public ProductQuantity subtract(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        
        int newValue = this.value - amount;
        if (newValue < MIN_QUANTITY) {
            throw new IllegalArgumentException("Result cannot be negative");
        }
        
        return ProductQuantity.of(newValue);
    }
    
    public ProductQuantity subtract(ProductQuantity other) {
        return subtract(other.value);
    }
    
    public ProductQuantity multiply(int multiplier) {
        if (multiplier < 0) {
            throw new IllegalArgumentException("Multiplier cannot be negative");
        }
        return ProductQuantity.of(this.value * multiplier);
    }
    
    public boolean isGreaterThan(ProductQuantity other) {
        return this.value > other.value;
    }
    
    public boolean isGreaterThan(int quantity) {
        return this.value > quantity;
    }
    
    public boolean isGreaterThanOrEqual(int quantity) {
        return this.value >= quantity;
    }
    
    public boolean isLessThan(int quantity) {
        return this.value < quantity;
    }
    
    public boolean isZero() {
        return this.value == MIN_QUANTITY;
    }
    
    public boolean isPositive() {
        return this.value > MIN_QUANTITY;
    }
    
    public boolean isAvailable() {
        return this.value > MIN_QUANTITY;
    }
    
    public boolean hasEnoughFor(int requestedQuantity) {
        return this.value >= requestedQuantity;
    }
    
    public int getValue() {
        return value;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ProductQuantity that = (ProductQuantity) o;
        return value == that.value;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return String.valueOf(value);
    }
}