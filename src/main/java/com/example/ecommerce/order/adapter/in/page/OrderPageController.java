package com.example.ecommerce.order.adapter.in.page;

import com.example.ecommerce.order.application.port.in.ManageShoppingCartUseCase;
import com.example.ecommerce.order.application.port.in.ProcessOrderUseCase;
import com.example.ecommerce.order.domain.order.PaymentMethod;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderPageController {
    private final ProcessOrderUseCase orderProcessingService;
    private final ManageShoppingCartUseCase cartApplicationFacade;
    private static final Long MOCK_CUSTOMER_ID = 1L;

    @GetMapping("/checkout")
    public String checkoutForm(Model model) {
        var cartDetail = cartApplicationFacade.getCartDetail(MOCK_CUSTOMER_ID);
        if (cartDetail.items().isEmpty()) {
            throw new IllegalStateException("장바구니가 비어있습니다.");
        }
        model.addAttribute("cartDetail", cartDetail);
        model.addAttribute("paymentMethods", PaymentMethod.values());
        model.addAttribute("orderRequest", new ProcessOrderRequestDto());
        return "order/checkout";
    }

    @PostMapping("/process")
    public String processOrder(@ModelAttribute ProcessOrderRequestDto request, Model model) {
        try {
            var result = orderProcessingService.processOrder(MOCK_CUSTOMER_ID, request.toShippingInfo(), request.getPaymentMethod(), null);
            if (result.paymentSuccessful()) {
                var orderDetail = orderProcessingService.getOrderDetail(result.orderId());
                model.addAttribute("orderDetail", orderDetail);
                return "order/complete";
            } else {
                model.addAttribute("error", "결제에 실패했습니다.");
                return "order/failure";
            }
        } catch (IllegalStateException | IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "order/failure";
        }
    }

    @GetMapping("/{orderId}")
    public String orderStatus(@PathVariable Long orderId, Model model) {
        var orderDetail = orderProcessingService.getOrderDetail(orderId);
        model.addAttribute("orderDetail", orderDetail);
        return "order/status";
    }
}