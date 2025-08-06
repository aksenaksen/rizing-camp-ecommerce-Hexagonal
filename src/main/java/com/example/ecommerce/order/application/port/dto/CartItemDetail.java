package com.example.ecommerce.order.application.port.dto;

public record CartItemDetail(
    Long productId,
    Long optionId,
    String productName,
    String optionName,
    int quantity,
    long unitPrice,
    long totalPrice
) {}

