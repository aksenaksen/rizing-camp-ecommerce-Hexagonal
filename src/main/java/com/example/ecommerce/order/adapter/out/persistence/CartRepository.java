package com.example.ecommerce.order.adapter.out.persistence;

import com.example.ecommerce.order.application.port.out.CartRepositoryPort;
import com.example.ecommerce.order.domain.cart.Cart;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CartRepository implements CartRepositoryPort {

    private final CartJpaRepository cartRepository;

    @Override
    public Optional<Cart> findByCustomerId( Long customerId){
        return cartRepository.findByCustomerId(customerId);
    }

    @Override
    public void save(Cart cart) {
        cartRepository.save(cart);
    }
}
