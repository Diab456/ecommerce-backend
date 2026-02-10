package com.ecommerce.ecommerce_backend.application.port.in;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

public interface ProductServicePort {
    
    Product createProduct(String name, String description, BigDecimal price, 
                         int stockQuantity, String sku, Category category);
    
    Product getProductById(UUID productId);
    
    List<Product> getAllProducts(int page, int size);
    
    List<Product> searchProducts(String keyword);
    
    Product updateProduct(UUID productId, String name, String description, BigDecimal price);
    
    void deleteProduct(UUID productId);
    
    List<Product> getProductsByCategory(Category category);
}