package com.example.ecommerce.order.application.port.dto;

public record OrderItemDetail(
    Long productId,
    Long optionId,
    String productName,
    String optionName,
    int quantity,
    long price
) {}