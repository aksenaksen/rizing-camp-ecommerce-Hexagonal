package com.example.ecommerce.product.domain;

import com.example.ecommerce.shared.AggregateRoot;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;

@Entity
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Product extends AggregateRoot {

    @Id
    @Column(name = "product_id")
    private Long id;

    private Long vendorId;

    private long categoryId;

    private String name;

    private String imageUrl;

    @OneToMany(mappedBy = "product",cascade = CascadeType.ALL , orphanRemoval = true, fetch = FetchType.LAZY)
    private List<ProductOption> options;

    public void addOption(ProductOption option){
        options.add(option);
        option.setProduct(this);
    }

    public void removeOption(ProductOption option){
        options.remove(option);
        option.setProduct(null);
    }

    public boolean hasStock(){
        return options.stream()
                .anyMatch(ProductOption::hasStock);
    }

    public boolean isAvailable(Long optionId, int quantity) {
        return getOptionById(optionId)
                .map(option -> option.getStock() >= quantity)
                .orElse(false);
    }

    public void decreaseStock(Long optionId, int quantity) {
        getOptionById(optionId)
                .ifPresent(option -> {
                    option.decreaseStock(quantity);
                });
    }

    public Optional<ProductOption> getOptionById(Long optionId) {
        return options.stream()
                .filter(o -> o.getId().equals(optionId))
                .findFirst();
    }

    public int getCurrentStock(Long optionId) {
        return getOptionById(optionId)
                .map(ProductOption::getStock)
                .orElse(0);
    }

}
