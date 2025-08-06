package com.example.ecommerce.order.application.service;

import com.example.ecommerce.order.application.port.dto.*;
import com.example.ecommerce.order.application.port.in.ProcessOrderUseCase;
import com.example.ecommerce.order.application.port.in.ManageShoppingCartUseCase;
import com.example.ecommerce.order.application.port.out.ExternalPaymentApiPort;
import com.example.ecommerce.order.application.port.out.OrderRepositoryPort;
import com.example.ecommerce.order.domain.event.OrderCompletedEvent;
import com.example.ecommerce.order.domain.event.StockDeductionItem;
import com.example.ecommerce.order.domain.order.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderProcessingService implements ProcessOrderUseCase {

    private final ManageShoppingCartUseCase cartApplicationFacade;
    private final ExternalPaymentApiPort paymentApiPort;
    private final OrderRepositoryPort orderRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public ProcessOrderResult processOrder(Long customerId, ShippingInfo shippingInfo, PaymentMethod paymentMethod, DiscountInfo coupon) {
        
        CartItemsResult cartItems = cartApplicationFacade.findCartItems(customerId);
        validateCartNotEmpty(cartItems);

        Order order = createOrderFromCart(customerId, cartItems, shippingInfo, coupon);
        orderRepository.save(order);

        boolean paymentSuccess = processPayment(order, paymentMethod);
        
        if (paymentSuccess) {
            handleSuccessfulPayment(order, cartItems, customerId);
        }

        return new ProcessOrderResult(
            order.getId(),
            paymentSuccess,
            order.getStatus().name()
        );
    }

    private void validateCartNotEmpty(CartItemsResult cartItems) {
        if (cartItems.items().isEmpty()) {
            throw new IllegalArgumentException("장바구니가 비어있습니다.");
        }
    }

    private Order createOrderFromCart(Long customerId, CartItemsResult cartItems, ShippingInfo shippingInfo, DiscountInfo coupon) {
        List<OrderItem> orderItems = cartItems.items().stream()
                .map(item -> new OrderItem(
                    item.productId(), 
                    item.optionId(), 
                    item.productName(),
                    item.optionName(),
                    item.quantity(),
                    item.unitPrice()
                ))
                .toList();

        Order order = Order.createOrder(customerId, orderItems, shippingInfo);
        if (coupon != null) {
            order.applyCoupon(coupon);
        }
        return order;
    }

    private boolean processPayment(Order order, PaymentMethod paymentMethod) {
        return paymentApiPort.processPayment(order, paymentMethod);
    }

    private void handleSuccessfulPayment(Order order, CartItemsResult cartItems, Long customerId) {
        order.paymentComplete();
        
        // 이벤트 발행으로 재고 차감 처리
        publishOrderCompletedEvent(order, cartItems);
        cartApplicationFacade.clearCart(customerId);
    }

    private void publishOrderCompletedEvent(Order order, CartItemsResult cartItems) {
        var stockDeductionItems = cartItems.items().stream()
                .map(item -> new StockDeductionItem(
                    item.productId(), item.optionId(), item.quantity()))
                .toList();
        
        OrderCompletedEvent event = new OrderCompletedEvent(
            order.getId(), 
            order.getCustomerId(), 
            stockDeductionItems, 
            LocalDateTime.now()
        );
        
        eventPublisher.publishEvent(event);
    }

    @Override
    public List<OrderSummary> getCustomerOrders(Long customerId) {
        return orderRepository.findByCustomerId(customerId).stream()
                .map(order -> new OrderSummary(
                        order.getId(),
                        order.getCustomerId(),
                        order.getStatus().name(),
                        order.getOrderItems().size()
                ))
                .toList();
    }

    @Override
    public OrderDetail getOrderDetail(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("주문을 찾을 수 없습니다."));
        
        List<OrderItemDetail> itemDetails = order.getOrderItems().stream()
                .map(item -> new OrderItemDetail(
                    item.productId(),
                    item.optionId(),
                    item.productName(),
                    item.optionName(),
                    item.quantity(),
                    item.price()
                ))
                .toList();
        
        return new OrderDetail(
            order.getId(),
            order.getCustomerId(),
            order.getStatus().name(),
            itemDetails,
            order.getOrderItems().size(),
            order.getShippingInfo()
        );
    }
}