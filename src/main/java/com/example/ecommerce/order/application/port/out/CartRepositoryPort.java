package com.example.ecommerce.order.application.port.out;

import com.example.ecommerce.order.domain.cart.Cart;

import java.util.Optional;

public interface CartRepositoryPort {

    Optional<Cart> findByCustomerId(Long customerId);
    void save(Cart cart);
}
