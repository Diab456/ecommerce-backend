package com.ecommerce.ecommerce_backend.api;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.ecommerce.ecommerce_backend.api.product.ProductController;
import com.ecommerce.ecommerce_backend.application.dto.request.product.CreateProductRequest;
import com.ecommerce.ecommerce_backend.application.port.in.ProductServicePort;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

@ExtendWith(MockitoExtension.class)
class ProductControllerTest {
    
    @Mock
    private ProductServicePort productService;
    
    @InjectMocks
    private ProductController productController;
    
    @Test
    void testCreateProduct_WithValidData_ShouldReturnCreated() {
        CreateProductRequest request = new CreateProductRequest(
            "Laptop",
            "High performance laptop",
            new BigDecimal("1500.00"),
            10,
            "LAPTOP-001",
            Category.ELECTRONICS
        );
        
        Product mockProduct = Product.builder()
            .name("Laptop")
            .description("High performance laptop")
            .price(new BigDecimal("1500.00"))
            .stockQuantity(10)
            .sku("LAPTOP-001")
            .category(Category.ELECTRONICS)
            .build();
        
        when(productService.createProduct(anyString(), anyString(), any(BigDecimal.class), 
            anyInt(), anyString(), any(Category.class)))
            .thenReturn(mockProduct);
        
        ResponseEntity<?> response = productController.createProduct(request);
        
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testGetProduct_WithValidId_ShouldReturnProduct() {
        UUID productId = UUID.randomUUID();
        
        Product mockProduct = Product.builder()
            .id(productId)
            .name("Laptop")
            .price(new BigDecimal("1500.00"))
            .stockQuantity(10)
            .sku("LAPTOP-001")
            .category(Category.ELECTRONICS)
            .build();
        
        when(productService.getProductById(any(UUID.class)))
            .thenReturn(mockProduct);
        
        ResponseEntity<?> response = productController.getProduct(productId);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testGetAllProducts_ShouldReturnProductList() {
        Product mockProduct = Product.builder()
            .name("Laptop")
            .price(new BigDecimal("1500.00"))
            .stockQuantity(10)
            .sku("LAPTOP-001")
            .category(Category.ELECTRONICS)
            .build();
        
        when(productService.getAllProducts(anyInt(), anyInt()))
            .thenReturn(List.of(mockProduct));
        
        ResponseEntity<?> response = productController.getAllProducts(0, 10);
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
    
    @Test
    void testSearchProducts_WithKeyword_ShouldReturnFilteredProducts() {
        Product mockProduct = Product.builder()
            .name("Laptop")
            .price(new BigDecimal("1500.00"))
            .stockQuantity(10)
            .sku("LAPTOP-001")
            .category(Category.ELECTRONICS)
            .build();
        
        when(productService.searchProducts(anyString()))
            .thenReturn(List.of(mockProduct));
        
        ResponseEntity<?> response = productController.searchProducts("Laptop");
        
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
    }
}