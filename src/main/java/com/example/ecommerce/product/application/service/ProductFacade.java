package com.example.ecommerce.product.application.service;

import com.example.ecommerce.product.application.port.in.ProductQueryUseCase;
import com.example.ecommerce.product.application.port.out.ProductRepositoryPort;
import com.example.ecommerce.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductFacade implements ProductQueryUseCase {

    private final ProductRepositoryPort productPort;

    @Override
    public List<Product> getProducts(String keyword) {

        List<Product> products = StringUtils.hasText(keyword)
                ? productPort.findByKeyword(keyword)
                : productPort.findAll();

        return products.stream()
                .filter(Product::hasStock)
                .toList();
    }

    @Override
    public Product getProductById(Long productId) {
        return productPort.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("해당하는 제품 ID가 존재하지 않습니다."));
    }
}
