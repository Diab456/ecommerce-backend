package com.ecommerce.ecommerce_backend.api.admin;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.ecommerce_backend.application.dto.response.common.ApiResponse;
import com.ecommerce.ecommerce_backend.application.port.out.OrderRepositoryPort;
import com.ecommerce.ecommerce_backend.application.port.out.ProductRepositoryPort;
import com.ecommerce.ecommerce_backend.application.port.out.UserRepositoryPort;

@RestController
@RequestMapping("/api/admin/dashboard")
@PreAuthorize("hasRole('ADMIN')")
public class DashboardController {
    
    private final UserRepositoryPort userRepository;
    private final ProductRepositoryPort productRepository;
    private final OrderRepositoryPort orderRepository;
    
    public DashboardController(UserRepositoryPort userRepository,
                              ProductRepositoryPort productRepository,
                              OrderRepositoryPort orderRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }
    
    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalUsers", userRepository.findAll(0, Integer.MAX_VALUE).size());
        stats.put("totalProducts", productRepository.findAll(0, Integer.MAX_VALUE).size());
        stats.put("totalOrders", orderRepository.findAll(0, Integer.MAX_VALUE).size());
        stats.put("totalRevenue", BigDecimal.ZERO);
        stats.put("pendingOrders", 0);
        
        return ResponseEntity.ok(ApiResponse.success("Dashboard stats retrieved successfully", stats));
    }
}