package com.example.ecommerce.product.application.port.out;

import com.example.ecommerce.product.domain.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepositoryPort {

    Optional<Product> findById(Long productId);
    List<Product> findAll();
    List<Product> findByKeyword(String keyword);
    Product save(Product product);
}
