package com.example.ecommerce.order.adapter.in.page;

import com.example.ecommerce.order.domain.order.PaymentMethod;
import com.example.ecommerce.order.domain.order.ShippingInfo;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProcessOrderRequestDto {
    private String recipient;
    private String address;
    private String phone;
    private PaymentMethod paymentMethod;

    public ShippingInfo toShippingInfo() {
        return new ShippingInfo(recipient, address, phone);
    }
}