package com.example.ecommerce.order.application.port.dto;

public record AddToCartResult(
    boolean success,
    String message
) {}

