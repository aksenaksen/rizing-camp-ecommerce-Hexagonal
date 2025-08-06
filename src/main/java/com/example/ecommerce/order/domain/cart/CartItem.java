package com.example.ecommerce.order.domain.cart;

import jakarta.persistence.Embeddable;

@Embeddable
public record CartItem(
        Long productId,
        String productName,
        Long optionId,
        String optionName,
        long price,
        int quantity
) {

    public static CartItem of(ProductInfo productInfo, int quantity){
        return new CartItem(
                productInfo.productId(),
                productInfo.productName(),
                productInfo.optionId(),
                productInfo.optionName(),
                productInfo.price(),
                quantity
        );
    }

    public CartItem increaseQty(int qty){
        return new CartItem(productId, productName, optionId, optionName, price, this.quantity + qty);
    }

    public long calculatePrice() {
        return price * quantity;
    }
}
