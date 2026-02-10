package com.ecommerce.ecommerce_backend.api.product;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.dto.response.product.ProductResponse;
import com.ecommerce.ecommerce_backend.application.port.in.ProductServicePort;
import com.ecommerce.ecommerce_backend.domain.model.product.Category;
import com.ecommerce.ecommerce_backend.domain.model.product.Product;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    
    private final ProductServicePort productService;
    
    public CategoryController(ProductServicePort productService) {
        this.productService = productService;
    }
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<String>>> getAllCategories() {
        List<String> categories = Arrays.stream(Category.values())
            .map(Enum::name)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success(categories));
    }
    
    @GetMapping("/{category}/products")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getProductsByCategory(
            @PathVariable String category) {
        
        Category categoryEnum = Category.valueOf(category.toUpperCase());
        List<Product> products = productService.getProductsByCategory(categoryEnum);
        
        List<ProductResponse> responses = products.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success(responses));
    }
    
    private ProductResponse mapToResponse(Product product) {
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