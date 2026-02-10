package com.ecommerce.ecommerce_backend.infrastructure.adapter.web;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.ProductRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.ProductEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper.ProductEntityMapper;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.repository.ProductJpaRepository;

@Component
public class ProductRepositoryAdapter implements ProductRepositoryPort {
    
    private final ProductJpaRepository jpaRepository;
    private final ProductEntityMapper mapper;
    
    public ProductRepositoryAdapter(ProductJpaRepository jpaRepository, ProductEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);
        ProductEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Product> findById(UUID productId) {
        return jpaRepository.findById(productId)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Product> findBySku(String sku) {
        return jpaRepository.findBySku(sku)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Product> findAll(int page, int size) {
        return jpaRepository.findAll(PageRequest.of(page, size))
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> findByCategory(Category category) {
        return jpaRepository.findByCategory(category.name())
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Product> searchByName(String keyword) {
        return jpaRepository.searchByName(keyword)
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void delete(UUID productId) {
        jpaRepository.deleteById(productId);
    }
    
    @Override
    public boolean existsBySku(String sku) {
        return jpaRepository.existsBySku(sku);
    }
}