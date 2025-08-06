package com.example.ecommerce.order.application.service;

import com.example.ecommerce.order.application.port.dto.*;
import com.example.ecommerce.order.application.port.in.ManageCartUseCase;
import com.example.ecommerce.order.application.port.out.CartRepositoryPort;
import com.example.ecommerce.order.domain.cart.Cart;
import com.example.ecommerce.order.domain.cart.ProductInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 순수한 Cart 도메인 서비스
 * Product 도메인에 대한 의존성이 전혀 없음
 */
@Service
@RequiredArgsConstructor
public class CartService implements ManageCartUseCase {

    private final CartRepositoryPort cartRepository;

    @Override
    @Transactional(readOnly = true)
    public CartItemsResult findCartItems(Long customerId) {
        Cart cart = getOrCreateCart(customerId);

        List<CartItemDetail> itemDetails = cart.getItems().stream()
                .map(item -> new CartItemDetail(
                    item.productId(),
                    item.optionId(),
                    item.productName(),
                    item.optionName(),
                    item.quantity(),
                    item.price(),
                    item.price() * item.quantity()
                ))
                .toList();

        long totalAmount = itemDetails.stream()
                .mapToLong(CartItemDetail::totalPrice)
                .sum();

        return new CartItemsResult(itemDetails, totalAmount);
    }

    @Override
    @Transactional
    public void addValidatedProductToCart(Long customerId, ProductInfo productInfo, int quantity) {
        Cart cart = getOrCreateCart(customerId);
        cart.addItem(productInfo, quantity);
        cartRepository.save(cart);
    }

    @Override
    @Transactional(readOnly = true)  
    public CartDetailResult getCartDetail(Long customerId) {
        CartItemsResult cartItems = findCartItems(customerId);
        
        return new CartDetailResult(
            customerId,
            cartItems.items(),
            cartItems.totalAmount()
        );
    }

    @Override
    @Transactional
    public void clearCart(Long customerId) {
        cartRepository.findByCustomerId(customerId)
                .ifPresent(cart -> {
                    cart.getItems().clear();
                    cartRepository.save(cart);
                });
    }

    private Cart getOrCreateCart(Long customerId) {
        return cartRepository.findByCustomerId(customerId)
                .orElse(new Cart(customerId));
    }
}