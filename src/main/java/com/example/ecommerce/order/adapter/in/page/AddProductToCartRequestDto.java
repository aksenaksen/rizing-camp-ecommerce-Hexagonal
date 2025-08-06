package com.example.ecommerce.order.adapter.in.page;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddProductToCartRequestDto {
    private Long productId;
    private Long optionId;
    private int quantity;
}