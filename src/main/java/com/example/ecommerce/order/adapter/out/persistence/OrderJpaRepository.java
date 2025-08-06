package com.example.ecommerce.order.adapter.out.persistence;

import com.example.ecommerce.order.domain.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderJpaRepository extends JpaRepository<Order, Long> {

    List<Order> findByCustomerId(Long customerId);
}
