package com.example.ecommerce.order.application.port.dto;

import com.example.ecommerce.order.domain.order.ShippingInfo;

import java.util.List;

public record OrderDetail(
    Long orderId,
    Long customerId,
    String status,
    List<OrderItemDetail> items,
    long totalAmount,
    ShippingInfo shippingInfo
) {}

