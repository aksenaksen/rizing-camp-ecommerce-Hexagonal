package com.example.ecommerce.product.application.port.in;

import com.example.ecommerce.product.application.port.dto.ProductAvailabilityQuery;
import com.example.ecommerce.product.application.port.dto.ProductAvailabilityResult;

import java.util.List;

public interface CheckProductAvailabilityUseCase {
    
    ProductAvailabilityResult checkAvailability(Long productId, Long optionId, int quantity);
    
    List<ProductAvailabilityResult> checkBulkAvailability(List<ProductAvailabilityQuery> queries);
}
