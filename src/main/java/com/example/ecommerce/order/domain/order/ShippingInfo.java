package com.example.ecommerce.order.domain.order;

import jakarta.persistence.Embeddable;

@Embeddable
public record ShippingInfo(
    String recipient,
    String address,
    String phone
) {}
