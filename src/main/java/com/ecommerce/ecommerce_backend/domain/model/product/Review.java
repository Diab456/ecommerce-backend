package com.ecommerce.ecommerce_backend.domain.model.product;

import java.time.LocalDateTime;
import java.util.UUID;

public class Review {
    
    private UUID id;
    private UUID productId;
    private UUID userId;
    private String userName;
    private Integer rating; // 1-5
    private String comment;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Private Constructor
    private Review() {}
    
    // Builder Pattern
    public static class Builder {
        private UUID id;
        private UUID productId;
        private UUID userId;
        private String userName;
        private Integer rating;
        private String comment;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }
        
        public Builder productId(UUID productId) {
            this.productId = productId;
            return this;
        }
        
        public Builder userId(UUID userId) {
            this.userId = userId;
            return this;
        }
        
        public Builder userName(String userName) {
            this.userName = userName;
            return this;
        }
        
        public Builder rating(Integer rating) {
            this.rating = rating;
            return this;
        }
        
        public Builder comment(String comment) {
            this.comment = comment;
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
        
        public Review build() {
            Review review = new Review();
            review.id = this.id != null ? this.id : UUID.randomUUID();
            review.productId = this.productId;
            review.userId = this.userId;
            review.userName = this.userName;
            review.rating = this.rating;
            review.comment = this.comment;
            review.createdAt = this.createdAt != null ? this.createdAt : LocalDateTime.now();
            review.updatedAt = this.updatedAt != null ? this.updatedAt : LocalDateTime.now();
            
            review.validate();
            return review;
        }
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    private void validate() {
        if (productId == null) {
            throw new IllegalArgumentException("Product ID cannot be null");
        }
        if (userId == null) {
            throw new IllegalArgumentException("User ID cannot be null");
        }
        if (rating == null || rating < 1 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
    }
    
    public void updateComment(String newComment) {
        this.comment = newComment;
        this.updatedAt = LocalDateTime.now();
    }
    
    public void updateRating(Integer newRating) {
        if (newRating < 1 || newRating > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        this.rating = newRating;
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters
    public UUID getId() {
        return id;
    }
    
    public UUID getProductId() {
        return productId;
    }
    
    public UUID getUserId() {
        return userId;
    }
    
    public String getUserName() {
        return userName;
    }
    
    public Integer getRating() {
        return rating;
    }
    
    public String getComment() {
        return comment;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return id.equals(review.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}