package com.ecommerce.ecommerce_backend.application.usecase.admin;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class GetDashboardStatsUseCase {
    
    public Map<String, Object> execute() {
        Map<String, Object> stats = new HashMap<>();
        
        stats.put("totalUsers", 0);
        stats.put("totalOrders", 0);
        stats.put("totalRevenue", BigDecimal.ZERO);
        stats.put("pendingOrders", 0);
        
        return stats;
    }
}