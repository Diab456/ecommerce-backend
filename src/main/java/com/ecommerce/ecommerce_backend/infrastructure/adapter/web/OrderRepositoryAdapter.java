package com.ecommerce.ecommerce_backend.infrastructure.adapter.web;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import com.ecommerce.ecommerce_backend.application.port.out.OrderRepositoryPort;
import com.ecommerce.ecommerce_backend.domain.model.order.Order;
import com.ecommerce.ecommerce_backend.domain.model.order.OrderStatus;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.entity.OrderEntity;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.mapper.OrderEntityMapper;
import com.ecommerce.ecommerce_backend.infrastructure.persistence.repository.OrderJpaRepository;

@Component
public class OrderRepositoryAdapter implements OrderRepositoryPort {
    
    private final OrderJpaRepository jpaRepository;
    private final OrderEntityMapper mapper;
    
    public OrderRepositoryAdapter(OrderJpaRepository jpaRepository, OrderEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Order save(Order order) {
        OrderEntity entity = mapper.toEntity(order);
        OrderEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Order> findById(UUID orderId) {
        return jpaRepository.findById(orderId)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Order> findByOrderNumber(String orderNumber) {
        return jpaRepository.findByOrderNumber(orderNumber)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Order> findByUserId(UUID userId) {
        return jpaRepository.findByUserId(userId)
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Order> findByStatus(OrderStatus status) {
        return jpaRepository.findByStatus(status.name())
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public List<Order> findAll(int page, int size) {
        return jpaRepository.findAll(PageRequest.of(page, size))
            .stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void delete(UUID orderId) {
        jpaRepository.deleteById(orderId);
    }
}