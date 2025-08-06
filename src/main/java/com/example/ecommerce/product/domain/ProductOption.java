package com.example.ecommerce.product.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ProductOption {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private long price;

    private int stock;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    private Product product;

    public void setProduct(Product product){
        this.product = product;
    }

    public void decreaseStock(int qty){
        if(stock - qty < 0){
            throw new RuntimeException("재고가 부족합니다.");
        }

        this.stock -= qty;
    }

    public boolean hasStock() {
        return stock > 0;
    }

    public ProductOption(Long id, String name, long price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }


}
