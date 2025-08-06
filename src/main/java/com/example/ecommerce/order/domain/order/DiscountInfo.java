package com.example.ecommerce.order.domain.order;

public record DiscountInfo(
        long couponId,
        String couponName,
        long discountAmount
) {
}
