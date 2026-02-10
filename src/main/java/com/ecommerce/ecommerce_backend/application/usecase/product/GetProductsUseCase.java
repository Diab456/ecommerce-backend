package com.ecommerce.ecommerce_backend.application.usecase.product;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;

import java.util.List;

public class GetProductsUseCase {
    
    public List<Product> execute(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }
        
        return List.of();
    }
}