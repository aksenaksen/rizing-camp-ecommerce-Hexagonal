package com.example.ecommerce.product.application.port.out;

import com.example.ecommerce.product.application.in.StockDeductionCommand;
import com.example.ecommerce.product.domain.Product;

public interface ProductServicePort {
    Product findById(Long productId);
    boolean isAvailable(Long productId, Long optionId, int qty);
    void stockDeduction(StockDeductionCommand command);
}
