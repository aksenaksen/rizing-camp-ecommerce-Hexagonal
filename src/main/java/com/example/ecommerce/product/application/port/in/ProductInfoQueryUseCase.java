package com.example.ecommerce.product.application.port.in;

import com.example.ecommerce.order.domain.cart.ProductInfo;

import java.util.Optional;

public interface ProductInfoQueryUseCase {
    Optional<ProductInfo> getProductInfo(Long productId, Long optionId);
}