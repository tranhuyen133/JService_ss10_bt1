package re.bai1_ss10.controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import re.bai1_ss10.dto.CartItemRequest;
import re.bai1_ss10.model.CartItem;
import re.bai1_ss10.service.CartService;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public CartItem addToCart(
            @Valid @RequestBody CartItemRequest request
    ) {

        log.info(
                "API ADD CART được gọi với userId={}, productId={}",
                request.getUserId(),
                request.getProductId()
        );

        return cartService.addToCart(request);
    }

    @GetMapping("/{userId}")
    public List<CartItem> getCart(
            @PathVariable String userId
    ) {

        log.info("API GET CART được gọi với userId={}", userId);

        return cartService.getCartByUserId(userId);
    }
}