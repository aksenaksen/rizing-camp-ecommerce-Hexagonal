package com.example.ecommerce.order.adapter.in.page;

import com.example.ecommerce.order.application.port.in.ManageShoppingCartUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartPageController {
    private final ManageShoppingCartUseCase cartApplicationFacade;
    private static final Long MOCK_CUSTOMER_ID = 1L;

    @GetMapping
    public String displayCart(Model model) {
        var cartDetail = cartApplicationFacade.getCartDetail(MOCK_CUSTOMER_ID);
        model.addAttribute("cartDetail", cartDetail);
        return "cart/list";
    }

    @PostMapping("/add")
    public String addProductToCart(@ModelAttribute AddProductToCartRequestDto request, Model model) {
        var result = cartApplicationFacade.addProductToCart(
                MOCK_CUSTOMER_ID,
                request.getProductId(),
                request.getOptionId(),
                request.getQuantity()
        );
        
        if (!result.success()) {
            model.addAttribute("error", result.message());
            return "redirect:/cart?error=" + result.message();
        }
        
        return "redirect:/cart";
    }
}