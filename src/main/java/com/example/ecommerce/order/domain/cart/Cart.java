package com.example.ecommerce.order.domain.cart;

import com.example.ecommerce.shared.AggregateRoot;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class Cart extends AggregateRoot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long customerId;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "cart_item", joinColumns = @JoinColumn(name = "cart_id")
    )
    private List<CartItem> items = new ArrayList<>();

    public Cart(Long customerId) {
        this.customerId = customerId;
    }

    public void addItem(ProductInfo productInfo, int quantity) {
        validateStock(productInfo, quantity);
        
        // 이미 담겨있는 상품/옵션 조합인지 확인
        items.stream()
                .filter(item -> item.productId().equals(productInfo.productId()) && item.optionId().equals(productInfo.optionId()))
                .findFirst()
                .ifPresentOrElse(
                        item -> item.increaseQty(quantity), // 있으면 수량 증가
                        () -> items.add(CartItem.of(productInfo, quantity)) // 없으면 새로 추가
                );
    }

    public void addProduct(ProductInfo productInfo, int quantity) {
        addItem(productInfo, quantity);
    }

    private void validateStock(ProductInfo productInfo, int quantity) {
        if (productInfo.stock() < quantity) {
            throw new IllegalStateException("상품의 재고가 부족하여 장바구니에 담을 수 없습니다.");
        }
    }

    public long calculateTotalPrice() {
        return items.stream().mapToLong(CartItem::calculatePrice).sum();
    }

}
