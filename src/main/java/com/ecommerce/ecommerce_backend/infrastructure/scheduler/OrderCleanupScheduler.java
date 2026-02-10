package com.ecommerce.ecommerce_backend.infrastructure.scheduler;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class OrderCleanupScheduler {
    
    private static final Logger logger = LoggerFactory.getLogger(OrderCleanupScheduler.class);
    
    @Scheduled(cron = "0 0 2 * * ?")
    public void cleanupOldOrders() {
        logger.info("Starting order cleanup at {}", LocalDateTime.now());
        
        logger.info("Order cleanup completed");
    }
    
    @Scheduled(cron = "0 0 * * * ?")
    public void processPendingOrders() {
        logger.info("Processing pending orders at {}", LocalDateTime.now());
        
        logger.info("Pending orders processed");
    }
}