package com.example.ecommerce.order.domain.order;

import com.example.ecommerce.shared.AggregateRoot;
import com.example.ecommerce.shared.message.event.OrderPaidEvent;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@NoArgsConstructor
public class Order extends AggregateRoot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    private Long customerId;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "order_items", joinColumns = @JoinColumn(name = "order_id")
    )
    private List<OrderItem> orderItems;

    private long originalPrice;
    private long discountedPrice;

    @Embedded
    private ShippingInfo shippingInfo;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
    private LocalDateTime orderDate;

    private Order(Long customerId, List<OrderItem> orderItems, ShippingInfo shippingInfo) {
        this.customerId = customerId;
        this.orderItems = orderItems;
        this.shippingInfo = shippingInfo;
        this.status = OrderStatus.PAYMENT_READY;
        this.orderDate = LocalDateTime.now();
        calculateTotalPrice();
    }

    public static Order createOrder(Long customerId, List<OrderItem> orderItems, ShippingInfo shippingInfo) {
        return new Order(customerId, orderItems, shippingInfo);
    }

    private void calculateTotalPrice() {
        this.originalPrice = orderItems.stream().mapToLong(OrderItem::calculatePrice).sum();
        this.discountedPrice = this.originalPrice;
    }

    public void applyCoupon(DiscountInfo coupon) {
        if (coupon == null) return;
        long priceAfterDiscount = this.originalPrice - coupon.discountAmount();
        this.discountedPrice = Math.round(priceAfterDiscount / 100.0) * 100;
    }

    public void paymentComplete() {
        if (this.status != OrderStatus.PAYMENT_READY) {
            throw new IllegalStateException("결제 대기 상태에서만 결제 완료가 가능합니다.");
        }
        this.status = OrderStatus.PAYMENT_COMPLETE;
        this.addDomainEvent(new OrderPaidEvent(this.id));
    }

    public void startShipping() {
        if (this.status != OrderStatus.PAYMENT_COMPLETE) {
            throw new IllegalStateException("결제가 완료되어야 배송을 시작할 수 있습니다.");
        }
        this.status = OrderStatus.SHIPPING_READY;
    }
}
