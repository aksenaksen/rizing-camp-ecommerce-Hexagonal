package com.example.ecommerce.product.application.in;

public record StockDeductionCommand(
        long productId,
        long optionId,
        int qty
) {

}
