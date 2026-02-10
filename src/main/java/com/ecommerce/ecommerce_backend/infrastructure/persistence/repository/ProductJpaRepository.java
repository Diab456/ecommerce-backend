package com.ecommerce.ecommerce_backend.infrastructure.persistence.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.ProductEntity;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductEntity, UUID> {
    
    Optional<ProductEntity> findBySku(String sku);
    
    boolean existsBySku(String sku);
    
    List<ProductEntity> findByCategory(String category);
    
    @Query("SELECT p FROM ProductEntity p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<ProductEntity> searchByName(@Param("keyword") String keyword);
    
    Page<ProductEntity> findByStatus(String status, Pageable pageable);
}