package com.example.ecommerce.product.application.handler;

import com.example.ecommerce.order.domain.event.OrderCompletedEvent;
import com.example.ecommerce.product.application.port.out.ProductRepositoryPort;
import com.example.ecommerce.product.domain.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderCompletedEventHandler {

    private final ProductRepositoryPort productRepository;

    @EventListener
    public void handle(OrderCompletedEvent event) {
        event.items().forEach(item -> {
            Product product = productRepository.findById(item.productId())
                    .orElseThrow(() -> new IllegalArgumentException("Product not found: " + item.productId()));
            
            product.decreaseStock(item.optionId(), item.quantity());
            productRepository.save(product);
        });
    }
}