package com.example.ecommerce.order.domain.event;

public record StockDeductionItem(
    Long productId,
    Long optionId,
    int quantity
) {}