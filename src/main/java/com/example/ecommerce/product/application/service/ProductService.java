package com.example.ecommerce.product.application.service;

import com.example.ecommerce.product.application.in.StockDeductionCommand;
import com.example.ecommerce.product.application.port.out.ProductRepositoryPort;
import com.example.ecommerce.product.application.port.out.ProductServicePort;
import com.example.ecommerce.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService implements ProductServicePort {

    private final ProductRepositoryPort productRepository;

    public boolean isAvailable(Long productId, Long optionId, int qty) {
        Product product = findById(productId);
        if (!product.isAvailable(optionId, qty)) {
            throw new IllegalStateException("상품의 재고가 부족합니다: " + product.getName());
        }
        return true;
    }

    public Product findById(Long productId){
        return productRepository.findById(productId)
                .orElseThrow();
    }

    public void stockDeduction(StockDeductionCommand command){
        Product product = findById(command.productId());
        product.decreaseStock(command.optionId(),command.qty());
        productRepository.save(product);
    }

}
