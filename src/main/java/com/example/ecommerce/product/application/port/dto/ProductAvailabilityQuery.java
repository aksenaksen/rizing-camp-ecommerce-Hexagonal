package com.example.ecommerce.product.application.port.dto;

public record ProductAvailabilityQuery(
    Long productId,
    Long optionId,
    int quantity
) {}