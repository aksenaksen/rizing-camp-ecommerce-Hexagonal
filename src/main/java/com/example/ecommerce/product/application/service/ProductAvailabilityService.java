package com.example.ecommerce.product.application.service;

import com.example.ecommerce.product.application.port.dto.ProductAvailabilityQuery;
import com.example.ecommerce.product.application.port.in.CheckProductAvailabilityUseCase;
import com.example.ecommerce.product.application.port.dto.ProductAvailabilityResult;
import com.example.ecommerce.product.application.port.out.ProductRepositoryPort;
import com.example.ecommerce.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductAvailabilityService implements CheckProductAvailabilityUseCase {

    private final ProductRepositoryPort productRepository;

    @Override
    public ProductAvailabilityResult checkAvailability(Long productId, Long optionId, int quantity) {
        try {
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new IllegalArgumentException("Product not found"));
            
            boolean available = product.isAvailable(optionId, quantity);
            int currentStock = product.getCurrentStock(optionId);
            
            return new ProductAvailabilityResult(
                productId,
                optionId,
                available,
                currentStock,
                available ? "재고 충분" : "재고 부족"
            );
        } catch (Exception e) {
            return new ProductAvailabilityResult(
                productId,
                optionId,
                false,
                0,
                "상품을 찾을 수 없습니다: " + e.getMessage()
            );
        }
    }

    @Override
    public List<ProductAvailabilityResult> checkBulkAvailability(List<ProductAvailabilityQuery> queries) {
        return queries.stream()
                .map(query -> checkAvailability(query.productId(), query.optionId(), query.quantity()))
                .toList();
    }
}