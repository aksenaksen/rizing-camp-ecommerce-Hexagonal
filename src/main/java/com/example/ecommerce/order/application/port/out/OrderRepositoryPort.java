package com.example.ecommerce.order.application.port.out;

import com.example.ecommerce.order.domain.order.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepositoryPort {
    Optional<Order> findById(Long orderId);
    List<Order> findByCustomerId(Long customerId);
    Order save(Order order);
}
