package com.example.ecommerce.order.application.port.in;

import com.example.ecommerce.order.application.port.dto.OrderDetail;
import com.example.ecommerce.order.application.port.dto.OrderSummary;
import com.example.ecommerce.order.application.port.dto.ProcessOrderResult;
import com.example.ecommerce.order.domain.order.DiscountInfo;
import com.example.ecommerce.order.domain.order.PaymentMethod;
import com.example.ecommerce.order.domain.order.ShippingInfo;

import java.util.List;

public interface ProcessOrderUseCase {

    ProcessOrderResult processOrder(Long customerId, ShippingInfo shippingInfo, PaymentMethod paymentMethod, DiscountInfo coupon);

    List<OrderSummary> getCustomerOrders(Long customerId);

    OrderDetail getOrderDetail(Long orderId);
}
