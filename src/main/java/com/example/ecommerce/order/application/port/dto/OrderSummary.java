package com.example.ecommerce.order.application.port.dto;

public record OrderSummary(
    Long orderId,
    Long customerId,
    String status,
    long totalAmount
) {}