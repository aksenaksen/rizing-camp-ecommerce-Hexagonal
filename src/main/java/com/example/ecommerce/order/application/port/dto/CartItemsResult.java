package com.example.ecommerce.order.application.port.dto;

import java.util.List;

public record CartItemsResult(
    List<CartItemDetail> items,
    long totalAmount
) {}

