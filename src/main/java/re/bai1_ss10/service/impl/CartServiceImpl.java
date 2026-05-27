package re.bai1_ss10.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import re.bai1_ss10.dto.CartItemRequest;
import re.bai1_ss10.model.CartItem;
import re.bai1_ss10.repository.CartRepository;
import re.bai1_ss10.service.CartService;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Override
    public CartItem addToCart(CartItemRequest request) {

        log.info(
                "Nhận request thêm vào giỏ hàng: userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        Optional<CartItem> existingItem =
                cartRepository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                );

        if (existingItem.isPresent()) {

            CartItem item = existingItem.get();

            item.setQuantity(item.getQuantity() + request.getQuantity());

            log.info(
                    "Cộng dồn sản phẩm: productId={}, quantity mới={}",
                    item.getProductId(),
                    item.getQuantity()
            );

            return item;
        }

        CartItem newItem = new CartItem(
                null,
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        cartRepository.save(newItem);

        log.info(
                "Tạo mới sản phẩm trong giỏ: productId={}, quantity={}",
                newItem.getProductId(),
                newItem.getQuantity()
        );

        return newItem;
    }

    @Override
    public List<CartItem> getCartByUserId(String userId) {

        log.info("Lấy danh sách giỏ hàng của user={}", userId);

        return cartRepository.findByUserId(userId);
    }
}