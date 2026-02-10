package com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.domain.model.cart.Cart;
import com.ecommerce.ecommerce_backend.domain.model.cart.CartItem;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.CartEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.CartItemEntity;

@Component
public class CartEntityMapper {
    
    public CartEntity toEntity(Cart cart) {
        if (cart == null) {
            return null;
        }
        
        CartEntity entity = new CartEntity();
        entity.setId(cart.getId());
        entity.setUserId(cart.getUserId());
        entity.setTotalAmount(cart.getTotalAmount());
        entity.setTotalItems(cart.getTotalItems());
        entity.setCreatedAt(cart.getCreatedAt());
        entity.setUpdatedAt(cart.getUpdatedAt());
        entity.setExpiresAt(cart.getExpiresAt());
        
        // ✅ تحويل الـ Items
        List<CartItemEntity> itemEntities = cart.getItems().stream()
            .map(item -> {
                CartItemEntity itemEntity = new CartItemEntity();
                itemEntity.setId(item.getId());
                itemEntity.setCart(entity);  // ✅ ربط الـ Cart
                itemEntity.setProductId(item.getProductId());
                itemEntity.setProductName(item.getProductName());
                itemEntity.setProductImage(item.getProductImage());
                itemEntity.setUnitPrice(item.getUnitPrice());
                itemEntity.setQuantity(item.getQuantity());
                itemEntity.setTotalPrice(item.getTotalPrice());
                itemEntity.setAddedAt(item.getAddedAt());
                itemEntity.setUpdatedAt(item.getUpdatedAt());
                return itemEntity;
            })
            .collect(Collectors.toList());
        
        entity.setItems(itemEntities);  // ✅ ضبط الـ Items
        
        return entity;
    }
    
    public Cart toDomain(CartEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Cart.builder()
            .id(entity.getId())
            .userId(entity.getUserId())
            .items(entity.getItems().stream()
                .map(this::mapCartItemToDomain)
                .collect(Collectors.toList()))
            .createdAt(entity.getCreatedAt())
            .updatedAt(entity.getUpdatedAt())
            .expiresAt(entity.getExpiresAt())
            .build();
    }
    
    private CartItem mapCartItemToDomain(CartItemEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return CartItem.builder()
            .id(entity.getId())
            .productId(entity.getProductId())
            .productName(entity.getProductName())
            .productImage(entity.getProductImage())
            .unitPrice(entity.getUnitPrice())
            .quantity(entity.getQuantity())
            .addedAt(entity.getAddedAt())
            .updatedAt(entity.getUpdatedAt())
            .build();
    }
}