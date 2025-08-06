package com.example.ecommerce.order.domain.order;

import jakarta.persistence.Embeddable;

@Embeddable
public record OrderItem(
    Long productId,
    Long optionId,
    String productName,
    String optionName,
    int quantity,
    long price
) {
    public long calculatePrice() {
        return price * quantity;
    }
}
