package com.ecommerce.ecommerce_backend.infrastructure.adapter.stripe;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StripeConfig {
    
    @Value("${stripe.api.key:sk_test_default}")
    private String apiKey;
    
    public String getApiKey() {
        return apiKey;
    }
}