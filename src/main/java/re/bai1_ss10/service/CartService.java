package re.bai1_ss10.service;


import re.bai1_ss10.dto.CartItemRequest;
import re.bai1_ss10.model.CartItem;

import java.util.List;

public interface CartService {

    CartItem addToCart(CartItemRequest request);

    List<CartItem> getCartByUserId(String userId);
}