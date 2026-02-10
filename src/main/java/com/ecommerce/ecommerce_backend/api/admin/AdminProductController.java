package com.ecommerce.ecommerce_backend.api.admin;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.request.product.CreateProductRequest;
import com.ecommerce.ecommerce_backend.application.dto.request.product.UpdateProductRequest;
import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.dto.response.product.ProductResponse;
import com.ecommerce.ecommerce_backend.application.port.in.ProductServicePort;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

@RestController
@RequestMapping("/api/admin/products")
@PreAuthorize("hasRole('ADMIN')")
public class AdminProductController {
    
    private final ProductServicePort productService;
    
    public AdminProductController(ProductServicePort productService) {
        this.productService = productService;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<Product> products = productService.getAllProducts(page, size);
        
        List<ProductResponse> response = products.stream()
            .map(this::toProductResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Products retrieved successfully", response));
    }
    
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@RequestBody CreateProductRequest request) {
        Product product = productService.createProduct(
            request.getName(),
            request.getDescription(),
            request.getPrice(),
            request.getStockQuantity(),
            request.getSku(),
            request.getCategory()
        );
        
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(ApiResponse.success("Product created successfully", toProductResponse(product)));
    }
    
    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(
            @PathVariable UUID productId,
            @RequestBody UpdateProductRequest request) {
        Product product = productService.updateProduct(
            productId,
            request.getName(),
            request.getDescription(),
            request.getPrice()
        );
        
        return ResponseEntity.ok(ApiResponse.success("Product updated successfully", toProductResponse(product)));
    }
    
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable UUID productId) {
        productService.deleteProduct(productId);
        return ResponseEntity.ok(ApiResponse.success("Product deleted successfully", null));
    }
    
    @PutMapping("/{productId}/stock")
    public ResponseEntity<ApiResponse<ProductResponse>> updateStock(
            @PathVariable UUID productId,
            @RequestParam Integer quantity) {
        Product product = productService.getProductById(productId);
        product.updateStock(quantity);
        
        return ResponseEntity.ok(ApiResponse.success("Stock updated successfully", toProductResponse(product)));
    }
    
    private ProductResponse toProductResponse(Product product) {
        return new ProductResponse(
            product.getId(),
            product.getName(),
            product.getDescription(),
            product.getPrice(),
            product.getStockQuantity(),
            product.getSku(),
            product.getCategory().name(),
            product.getStatus().name(),
            product.getImageUrls(),
            product.getAverageRating(),
            product.getTotalReviews(),
            product.getCreatedAt()
        );
    }
}