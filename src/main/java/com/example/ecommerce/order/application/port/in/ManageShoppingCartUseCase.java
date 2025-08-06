package com.example.ecommerce.order.application.port.in;

import com.example.ecommerce.order.application.port.dto.AddToCartResult;
import com.example.ecommerce.order.application.port.dto.CartDetailResult;
import com.example.ecommerce.order.application.port.dto.CartItemsResult;

public interface ManageShoppingCartUseCase {

    CartItemsResult findCartItems(Long customerId);

    AddToCartResult addProductToCart(Long customerId, Long productId, Long optionId, int quantity);

    CartDetailResult getCartDetail(Long customerId);

    void clearCart(Long customerId);
}
