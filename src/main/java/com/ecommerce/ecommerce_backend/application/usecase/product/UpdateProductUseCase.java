package com.ecommerce.ecommerce_backend.application.usecase.product;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class UpdateProductUseCase {
    
    public Product execute(UUID productId, String name, String description, BigDecimal price) {
        Objects.requireNonNull(productId, "Product ID cannot be null");
        Objects.requireNonNull(name, "Product name cannot be null");
        Objects.requireNonNull(price, "Price cannot be null");
        
        return Product.builder()
            .id(productId)
            .name(name)
            .description(description)
            .price(price)
            .build();
    }
}