package com.ecommerce.ecommerce_backend.application.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.ecommerce.ecommerce_backend.application.port.in.ProductServicePort;
import com.ecommerce.ecommerce_backend.application.port.out.ProductRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

@Service
public class ProductService implements ProductServicePort {
    
    private final ProductRepositoryPort productRepository;
    
    public ProductService(ProductRepositoryPort productRepository) {
        this.productRepository = productRepository;
    }
    
    @Override
    public Product createProduct(String name, String description, BigDecimal price,
                                int stockQuantity, String sku, Category category) {
        Product product = Product.builder()
            .name(name)
            .description(description)
            .price(price)
            .stockQuantity(stockQuantity)
            .sku(sku)
            .category(category)
            .build();
        
        return productRepository.save(product);
    }
    
    @Override
    public Product getProductById(UUID productId) {
        return productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
    }
    
    @Override
    public List<Product> getAllProducts(int page, int size) {
        return productRepository.findAll(page, size);
    }
    
    @Override
    public List<Product> searchProducts(String keyword) {
        return productRepository.searchByName(keyword);
    }
    
    @Override
    public Product updateProduct(UUID productId, String name, String description, BigDecimal price) {
        Product product = getProductById(productId);
        product.updatePrice(price);
        return productRepository.save(product);
    }
    
    @Override
    public void deleteProduct(UUID productId) {
        productRepository.delete(productId);
    }
    
    @Override
    public List<Product> getProductsByCategory(Category category) {
        return productRepository.findByCategory(category);
    }
}