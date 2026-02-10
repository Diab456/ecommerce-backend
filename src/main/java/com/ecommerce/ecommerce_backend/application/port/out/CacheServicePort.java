package com.ecommerce.ecommerce_backend.application.port.out;

import java.util.Optional;

public interface CacheServicePort {
    
    void put(String key, Object value);
    
    void put(String key, Object value, long ttlSeconds);
    
    <T> Optional<T> get(String key, Class<T> type);
    
    void delete(String key);
    
    void clear();
    
    boolean exists(String key);
}