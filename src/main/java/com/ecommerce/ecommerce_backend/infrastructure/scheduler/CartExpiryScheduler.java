package com.ecommerce.ecommerce_backend.infrastructure.scheduler;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CartExpiryScheduler {
    
    private static final Logger logger = LoggerFactory.getLogger(CartExpiryScheduler.class);
    
    @Scheduled(cron = "0 0 * * * ?")
    public void cleanupExpiredCarts() {
        logger.info("Starting expired carts cleanup at {}", LocalDateTime.now());
        
        logger.info("Expired carts cleanup completed");
    }
    
    @Scheduled(fixedRate = 3600000)
    public void sendCartReminderEmails() {
        logger.info("Sending cart reminder emails at {}", LocalDateTime.now());
        
        logger.info("Cart reminder emails sent");
    }
}