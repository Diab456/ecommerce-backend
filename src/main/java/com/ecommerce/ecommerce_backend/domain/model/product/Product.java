package com.ecommerce.ecommerce_backend.domain.model.product;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class Product {

    private UUID id;
    private String name;
    private String description;
    private BigDecimal price;
    private int stockQuantity;
    private String sku;
    private Category category;
    private ProductStatus status;
    private List<String> imageUrls;
    private double averageRating;
    private int totalReviews;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Private Constructor
    private Product() {}

    // =======================
    // Builder Pattern
    // =======================
    public static class Builder {

        private UUID id;
        private String name;
        private String description;
        private BigDecimal price;
        private Integer stockQuantity;
        private String sku;
        private Category category;
        private ProductStatus status;
        private List<String> imageUrls;
        private Double averageRating;
        private Integer totalReviews;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public Builder stockQuantity(Integer stockQuantity) {
            this.stockQuantity = stockQuantity;
            return this;
        }

        public Builder sku(String sku) {
            this.sku = sku;
            return this;
        }

        public Builder category(Category category) {
            this.category = category;
            return this;
        }

        public Builder status(ProductStatus status) {
            this.status = status;
            return this;
        }

        public Builder imageUrls(List<String> imageUrls) {
            this.imageUrls = imageUrls;
            return this;
        }

        public Builder averageRating(Double averageRating) {
            this.averageRating = averageRating;
            return this;
        }

        public Builder totalReviews(Integer totalReviews) {
            this.totalReviews = totalReviews;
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

        public Product build() {
            Product product = new Product();

            // استخدام Objects.requireNonNullElseGet لتجنب Ternary Trap
            product.id = Objects.requireNonNullElseGet(this.id, UUID::randomUUID);
            product.name = this.name;
            product.description = this.description;
            product.price = this.price;
            product.stockQuantity = Objects.requireNonNullElse(this.stockQuantity, 0);
            product.sku = this.sku;
            product.category = this.category;
            product.status = Objects.requireNonNullElse(this.status, ProductStatus.AVAILABLE);
            product.imageUrls = Objects.requireNonNullElseGet(this.imageUrls, ArrayList::new);
            product.averageRating = Objects.requireNonNullElse(this.averageRating, 0.0);
            product.totalReviews = Objects.requireNonNullElse(this.totalReviews, 0);
            product.createdAt = Objects.requireNonNullElseGet(this.createdAt, LocalDateTime::now);
            product.updatedAt = Objects.requireNonNullElseGet(this.updatedAt, LocalDateTime::now);

            product.validate();
            product.updateStatus();
            return product;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    // =======================
    // Domain Validation
    // =======================
    private void validate() {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero");
        }
        if (stockQuantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be empty");
        }
        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }
    }

    // =======================
    // Domain Behavior Methods
    // =======================
    public void updateStock(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Stock quantity cannot be negative");
        }
        this.stockQuantity = quantity;
        this.updatedAt = LocalDateTime.now();
        updateStatus();
    }

    public void reduceStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        if (this.stockQuantity < quantity) {
            throw new IllegalStateException("Insufficient stock available");
        }
        this.stockQuantity -= quantity;
        this.updatedAt = LocalDateTime.now();
        updateStatus();
    }

    public void increaseStock(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        this.stockQuantity += quantity;
        this.updatedAt = LocalDateTime.now();
        updateStatus();
    }

    public void updatePrice(BigDecimal newPrice) {
        if (newPrice == null || newPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        this.price = newPrice;
        this.updatedAt = LocalDateTime.now();
    }

    public void updateRating(double newRating) {
        if (newRating < 0 || newRating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }

        double totalRating = this.averageRating * this.totalReviews;
        this.totalReviews++;
        this.averageRating = (totalRating + newRating) / this.totalReviews;
        this.updatedAt = LocalDateTime.now();
    }

    public void addImage(String imageUrl) {
        if (imageUrl == null || imageUrl.isBlank()) {
            throw new IllegalArgumentException("Image URL cannot be empty");
        }
        this.imageUrls.add(imageUrl);
        this.updatedAt = LocalDateTime.now();
    }

    public void removeImage(String imageUrl) {
        this.imageUrls.remove(imageUrl);
        this.updatedAt = LocalDateTime.now();
    }

    public void discontinue() {
        this.status = ProductStatus.DISCONTINUED;
        this.updatedAt = LocalDateTime.now();
    }

    public void markAsComingSoon() {
        this.status = ProductStatus.COMING_SOON;
        this.updatedAt = LocalDateTime.now();
    }

    private void updateStatus() {
        if (this.stockQuantity == 0 && this.status != ProductStatus.DISCONTINUED) {
            this.status = ProductStatus.OUT_OF_STOCK;
        } else if (this.stockQuantity > 0 && this.status == ProductStatus.OUT_OF_STOCK) {
            this.status = ProductStatus.AVAILABLE;
        }
    }

    public boolean isAvailable() {
        return this.status == ProductStatus.AVAILABLE && this.stockQuantity > 0;
    }

    public boolean hasStock(int requestedQuantity) {
        return this.stockQuantity >= requestedQuantity;
    }

    public BigDecimal calculateTotalPrice(int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        return this.price.multiply(BigDecimal.valueOf(quantity));
    }

    // =======================
    // Getters
    // =======================
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public String getSku() {
        return sku;
    }

    public Category getCategory() {
        return category;
    }

    public ProductStatus getStatus() {
        return status;
    }

    public List<String> getImageUrls() {
        return new ArrayList<>(imageUrls); // Defensive copy
    }

    public double getAverageRating() {
        return averageRating;
    }

    public int getTotalReviews() {
        return totalReviews;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // =======================
    // Object Methods
    // =======================
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id.equals(product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stockQuantity=" + stockQuantity +
                ", status=" + status +
                '}';
    }
}