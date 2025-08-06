package com.example.ecommerce.product.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

    private Product product;

    @BeforeEach
    void setUp() {
        // options 필드가 null일 경우 초기화 필요
        product = new Product(1L, 100L, 10L, "테스트 상품", "image.jpg", new ArrayList<>());
    }

    @Test
    void addOption_shouldAddOptionAndSetProduct() {
        ProductOption option = new ProductOption(1L, "옵션1", 1000, 10);

        product.addOption(option);

        assertTrue(product.getOptions().contains(option));
        assertEquals(product, option.getProduct());
    }

    @Test
    void removeOption_shouldRemoveOptionAndUnsetProduct() {
        ProductOption option = new ProductOption(1L, "옵션1", 1000, 10);

        product.addOption(option);
        assertTrue(product.getOptions().contains(option));

        product.removeOption(option);

        assertFalse(product.getOptions().contains(option));
        assertNull(option.getProduct());
    }

    @Test
    void hasStock_returnsTrueIfAnyOptionHasStock() {
        ProductOption option1 = new ProductOption(1L, "옵션1", 1000, 0);
        ProductOption option2 = new ProductOption(2L, "옵션2", 2000, 5);

        product.addOption(option1);
        product.addOption(option2);

        assertTrue(product.hasStock());
    }

    @Test
    void hasStock_returnsFalseIfNoOptionHasStock() {
        ProductOption option1 = new ProductOption(1L, "옵션1", 1000, 0);
        ProductOption option2 = new ProductOption(2L, "옵션2", 2000, 0);

        product.addOption(option1);
        product.addOption(option2);

        assertFalse(product.hasStock());
    }

    @Test
    void isAvailable_returnsTrueWhenOptionHasEnoughStock() {
        ProductOption option = new ProductOption(1L, "옵션1", 1000, 10);

        product.addOption(option);

        assertTrue(product.isAvailable(option.getId(), 5));
    }

    @Test
    void isAvailable_returnsFalseWhenOptionNotFound() {
        assertFalse(product.isAvailable(999L, 1));
    }

    @Test
    void isAvailable_returnsFalseWhenOptionHasNotEnoughStock() {
        ProductOption option = new ProductOption(1L, "옵션1", 1000, 2);

        product.addOption(option);

        assertFalse(product.isAvailable(option.getId(), 3));
    }

    @Test
    void decreaseStock_decreasesStockCorrectly() {
        ProductOption option = new ProductOption(1L, "옵션1", 1000, 10);

        product.addOption(option);

        product.decreaseStock(option.getId(), 3);

        assertEquals(7, option.getStock());
    }

    @Test
    void decreaseStock_throwsExceptionWhenStockIsInsufficient() {
        ProductOption option = new ProductOption(1L, "옵션1", 1000, 2);

        product.addOption(option);

        assertThrows(RuntimeException.class, () -> product.decreaseStock(option.getId(), 5));
    }

}
