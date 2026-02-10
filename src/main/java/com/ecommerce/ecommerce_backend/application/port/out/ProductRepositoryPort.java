package com.ecommerce.ecommerce_backend.application.port.out;

import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepositoryPort {
    
    Product save(Product product);
    
    Optional<Product> findById(UUID productId);
    
    Optional<Product> findBySku(String sku);
    
    List<Product> findAll(int page, int size);
    
    List<Product> findByCategory(Category category);
    
    List<Product> searchByName(String keyword);
    
    void delete(UUID productId);
    
    boolean existsBySku(String sku);
}