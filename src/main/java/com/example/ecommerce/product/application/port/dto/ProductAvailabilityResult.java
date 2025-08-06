package com.example.ecommerce.product.application.port.dto;

public record ProductAvailabilityResult(
    Long productId,
    Long optionId,
    boolean available,
    int currentStock,
    String message
) {}