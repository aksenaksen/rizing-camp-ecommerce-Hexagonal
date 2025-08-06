package com.example.ecommerce.order.application.service;

import com.example.ecommerce.order.application.port.dto.*;
import com.example.ecommerce.order.application.port.in.ManageCartUseCase;
import com.example.ecommerce.order.application.port.in.ManageShoppingCartUseCase;
import com.example.ecommerce.product.application.port.in.CheckProductAvailabilityUseCase;
import com.example.ecommerce.product.application.port.in.ProductInfoQueryUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 애플리케이션 계층에서 Cart와 Product 도메인을 조합
 * 도메인 경계는 유지하되, 비즈니스 요구사항을 충족
 */
@Service
@RequiredArgsConstructor
public class CartServiceFacade implements ManageShoppingCartUseCase {

    private final ManageCartUseCase manageCartUseCase;
    private final CheckProductAvailabilityUseCase productAvailabilityUseCase;
    private final ProductInfoQueryUseCase productInfoQueryService;

    @Override
    public CartItemsResult findCartItems(Long customerId) {
        return manageCartUseCase.findCartItems(customerId);
    }

    @Override
    public AddToCartResult addProductToCart(Long customerId, Long productId, Long optionId, int quantity) {
        try {
            // 1. Product 도메인에서 재고 확인
            var availabilityResult = productAvailabilityUseCase.checkAvailability(productId, optionId, quantity);
            if (!availabilityResult.available()) {
                return new AddToCartResult(false, availabilityResult.message());
            }

            // 2. Product 도메인에서 상품 정보 조회
            var productInfo = productInfoQueryService.getProductInfo(productId, optionId)
                    .orElseThrow(() -> new IllegalArgumentException("상품 또는 옵션을 찾을 수 없습니다."));

            // 3. Cart 도메인에서 장바구니 추가 (ProductInfo는 DTO로 전달)
            manageCartUseCase.addValidatedProductToCart(customerId, productInfo, quantity);

            return new AddToCartResult(true, "장바구니에 추가되었습니다.");
        } catch (Exception e) {
            return new AddToCartResult(false, "장바구니 추가 실패: " + e.getMessage());
        }
    }

    @Override
    public CartDetailResult getCartDetail(Long customerId) {
        return manageCartUseCase.getCartDetail(customerId);
    }

    @Override
    public void clearCart(Long customerId) {
        manageCartUseCase.clearCart(customerId);
    }
}