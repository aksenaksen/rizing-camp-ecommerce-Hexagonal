package com.example.ecommerce.order.application.port.out;

import com.example.ecommerce.order.domain.order.PaymentMethod;
import com.example.ecommerce.order.domain.order.Order;

public interface ExternalPaymentApiPort {

    boolean processPayment(Order order, PaymentMethod paymentMethod);
}
