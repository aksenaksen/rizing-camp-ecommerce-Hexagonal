package com.example.ecommerce.product.application.port.in;

import com.example.ecommerce.product.domain.Product;

import java.util.List;

public interface ProductQueryUseCase {
    List<Product> getProducts(String keyword);
    Product getProductById(Long productId);
}
