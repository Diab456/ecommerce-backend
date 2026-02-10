package com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.domain.model.product.ProductStatus;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.ProductEntity;

@Component
public class ProductEntityMapper {
    
    public ProductEntity toEntity(Product product) {
        if (product == null) {
            return null;
        }
        
        ProductEntity entity = new ProductEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setStockQuantity(product.getStockQuantity());
        entity.setSku(product.getSku());
        entity.setCategory(product.getCategory().name());
        entity.setStatus(product.getStatus().name());
        entity.setImageUrls(new ArrayList<>(product.getImageUrls()));
        entity.setAverageRating(product.getAverageRating());
        entity.setTotalReviews(product.getTotalReviews());
        entity.setCreatedAt(product.getCreatedAt());
        entity.setUpdatedAt(product.getUpdatedAt());
        
        return entity;
    }
    
    public Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Product.builder()
            .id(entity.getId())
            .name(entity.getName())
            .description(entity.getDescription())
            .price(entity.getPrice())
            .stockQuantity(entity.getStockQuantity())
            .sku(entity.getSku())
            .category(Category.valueOf(entity.getCategory()))
            .status(ProductStatus.valueOf(entity.getStatus()))
            .imageUrls(new ArrayList<>(entity.getImageUrls()))
            .averageRating(entity.getAverageRating())
            .totalReviews(entity.getTotalReviews())
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .build();
    }
}