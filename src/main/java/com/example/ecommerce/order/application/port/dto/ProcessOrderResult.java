package com.example.ecommerce.order.application.port.dto;

public record ProcessOrderResult(
    Long orderId,
    boolean paymentSuccessful,
    String orderStatus
) {}