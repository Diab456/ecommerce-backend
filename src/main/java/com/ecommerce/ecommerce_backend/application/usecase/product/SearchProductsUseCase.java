package com.ecommerce.ecommerce_backend.application.usecase.product;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;

import java.util.List;
import java.util.Objects;

public class SearchProductsUseCase {
    
    public List<Product> execute(String keyword) {
        Objects.requireNonNull(keyword, "Search keyword cannot be null");
        
        if (keyword.isBlank()) {
            throw new IllegalArgumentException("Search keyword cannot be empty");
        }
        
        return List.of();
    }
}