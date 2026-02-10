package com.ecommerce.ecommerce_backend.application.usecase.product;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;

import java.math.BigDecimal;
import java.util.Objects;

public class CreateProductUseCase {
    
    public Product execute(String name, String description, BigDecimal price, 
                          int stockQuantity, String sku, Category category) {
        Objects.requireNonNull(name, "Product name cannot be null");
        Objects.requireNonNull(description, "Description cannot be null");
        Objects.requireNonNull(price, "Price cannot be null");
        Objects.requireNonNull(sku, "SKU cannot be null");
        Objects.requireNonNull(category, "Category cannot be null");
        
        return Product.builder()
            .name(name)
            .description(description)
            .price(price)
            .stockQuantity(stockQuantity)
            .sku(sku)
            .category(category)
            .build();
    }
}