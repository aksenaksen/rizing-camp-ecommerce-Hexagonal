package com.example.ecommerce.product.adapter.out.persistence;

import com.example.ecommerce.product.domain.Category;
import com.example.ecommerce.product.application.port.out.ProductRepositoryPort;
import com.example.ecommerce.product.domain.Product;
import com.example.ecommerce.product.domain.ProductOption;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ProductRepository implements ProductRepositoryPort {

    private final ProductJpaRepository productRepository;

    @Override
    public Optional<Product> findById(Long productId) {
        return productRepository.findById(productId);
    }

    @Override
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> findByKeyword(String keyword) {
        return productRepository.findByNameContainsIgnoreCase(keyword);
    }

    @Override
    public Product save(Product product) {
        return productRepository.save(product);
    }


}
