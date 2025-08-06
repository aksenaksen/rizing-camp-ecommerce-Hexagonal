package com.example.ecommerce.order.application.port.dto;

import java.util.List;

public record CartDetailResult(
    Long customerId,
    List<CartItemDetail> items,
    long totalAmount
) {}