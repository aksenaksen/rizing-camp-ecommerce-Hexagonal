package com.example.ecommerce.order.domain.cart;

public record ProductInfo(
        Long productId,
        String productName,
        Long optionId,
        String optionName,
        long price,
        int stock
) {}