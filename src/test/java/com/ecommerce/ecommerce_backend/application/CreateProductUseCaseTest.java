package com.ecommerce.ecommerce_backend.application;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import com.ecommerce.ecommerce_backend.application.usecase.product.CreateProductUseCase;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

class CreateProductUseCaseTest {
    
    private final CreateProductUseCase createProductUseCase = new CreateProductUseCase();
    
    @Test
    void testExecute_WithValidData_ShouldCreateProduct() {
        Product product = createProductUseCase.execute(
            "Laptop",
            "High performance laptop",
            new BigDecimal("1500.00"),
            10,
            "LAPTOP-001",
            Category.ELECTRONICS
        );
        
        assertNotNull(product);
        assertEquals("Laptop", product.getName());
        assertEquals("High performance laptop", product.getDescription());
        assertEquals(new BigDecimal("1500.00"), product.getPrice());
        assertEquals(10, product.getStockQuantity());
        assertEquals("LAPTOP-001", product.getSku());
        assertEquals(Category.ELECTRONICS, product.getCategory());
    }
    
    @Test
    void testExecute_WithNullName_ShouldThrowException() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            createProductUseCase.execute(
                null,
                "Description",
                new BigDecimal("100.00"),
                10,
                "SKU-001",
                Category.ELECTRONICS
            );
        });
        assertNotNull(exception);
    }
    
    @Test
    void testExecute_WithNullPrice_ShouldThrowException() {
        NullPointerException exception = assertThrows(NullPointerException.class, () -> {
            createProductUseCase.execute(
                "Product",
                "Description",
                null,
                10,
                "SKU-001",
                Category.ELECTRONICS
            );
        });
        assertNotNull(exception);
    }
    
    @Test
    void testExecute_CreatedProductShouldBeAvailable() {
        Product product = createProductUseCase.execute(
            "Laptop",
            "High performance laptop",
            new BigDecimal("1500.00"),
            10,
            "LAPTOP-001",
            Category.ELECTRONICS
        );
        
        assertTrue(product.isAvailable());
    }
}