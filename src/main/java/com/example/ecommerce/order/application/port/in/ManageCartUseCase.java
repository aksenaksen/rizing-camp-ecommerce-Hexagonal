package com.example.ecommerce.order.application.port.in;

import com.example.ecommerce.order.application.port.dto.CartDetailResult;
import com.example.ecommerce.order.application.port.dto.CartItemsResult;
import com.example.ecommerce.order.domain.cart.ProductInfo;

/**
 * 순수한 Cart 도메인 UseCase
 * Product 도메인에 대한 직접적인 의존성이 없음
 */
public interface ManageCartUseCase {
    
    CartItemsResult findCartItems(Long customerId);
    
    void addValidatedProductToCart(Long customerId, ProductInfo productInfo, int quantity);
    
    CartDetailResult getCartDetail(Long customerId);
    
    void clearCart(Long customerId);
}