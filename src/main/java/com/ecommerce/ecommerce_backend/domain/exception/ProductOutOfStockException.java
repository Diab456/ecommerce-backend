package com.ecommerce.ecommerce_backend.domain.exception;

import java.util.UUID;

public class ProductOutOfStockException extends DomainException {
    
    public ProductOutOfStockException(UUID productId) {
        super("Product is out of stock with ID: " + productId);
    }
    
    public ProductOutOfStockException(UUID productId, int requestedQuantity, int availableQuantity) {
        super(String.format("Insufficient stock for product ID: %s. Requested: %d, Available: %d", 
            productId, requestedQuantity, availableQuantity));
    }
    
    public ProductOutOfStockException(String message) {
        super(message);
    }
}