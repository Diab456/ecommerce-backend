package com.ecommerce.ecommerce_backend.application.usecase.product;

import java.util.Objects;
import java.util.UUID;

public class DeleteProductUseCase {
    
    public void execute(UUID productId) {
        Objects.requireNonNull(productId, "Product ID cannot be null");
    }
}