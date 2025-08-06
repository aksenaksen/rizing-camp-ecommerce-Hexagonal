package com.example.ecommerce.product.application.service;

import com.example.ecommerce.order.domain.cart.ProductInfo;
import com.example.ecommerce.product.application.port.out.ProductRepositoryPort;
import com.example.ecommerce.product.application.port.in.ProductInfoQueryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductInfoQueryServiceImpl implements ProductInfoQueryUseCase {

    private final ProductRepositoryPort productRepository;

    @Override
    public Optional<ProductInfo> getProductInfo(Long productId, Long optionId) {
        return productRepository.findById(productId)
                .flatMap(product -> product.getOptionById(optionId)
                        .map(option -> new ProductInfo(
                                product.getId(),
                                product.getName(),
                                option.getId(),
                                option.getName(),
                                option.getPrice(),
                                option.getStock()
                        )));
    }
}