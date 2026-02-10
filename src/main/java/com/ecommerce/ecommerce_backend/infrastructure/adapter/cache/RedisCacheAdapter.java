package com.ecommerce.ecommerce_backend.infrastructure.adapter.cache;

import java.util.Optional;
import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.CacheServicePort;

@Component
public class RedisCacheAdapter implements CacheServicePort {
    
    private final RedisTemplate<String, Object> redisTemplate;
    
    public RedisCacheAdapter(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    
    @Override
    public void put(String key, Object value) {
        redisTemplate.opsForValue().set(key, value);
    }
    
    @Override
    public void put(String key, Object value, long ttlSeconds) {
        redisTemplate.opsForValue().set(key, value, ttlSeconds, TimeUnit.SECONDS);
    }
    
    @Override
    public <T> Optional<T> get(String key, Class<T> type) {
        Object value = redisTemplate.opsForValue().get(key);
        if (value != null && type.isInstance(value)) {
            return Optional.of(type.cast(value));
        }
        return Optional.empty();
    }
    
    @Override
    public void delete(String key) {
        redisTemplate.delete(key);
    }
    
    @Override
    public void clear() {
        redisTemplate.getConnectionFactory().getConnection().serverCommands().flushAll();
    }
    
    @Override
    public boolean exists(String key) {
        Boolean exists = redisTemplate.hasKey(key);
        return exists != null && exists;
    }
}