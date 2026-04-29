package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.cart.CartItemRequest;
import com.gaurav.bookstore.dto.cart.CartItemResponse;
import com.gaurav.bookstore.dto.cart.CartResponse;
import com.gaurav.bookstore.service.CartService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService {

    @Override
    public CartResponse getCart(String userEmail) {
        return emptyCart(userEmail);
    }

    @Override
    public CartResponse addItem(String userEmail, CartItemRequest request) {
        var item = new CartItemResponse(
                1L,
                request.bookId(),
                "Sample Book",
                request.quantity(),
                BigDecimal.valueOf(29.99),
                BigDecimal.valueOf(29.99).multiply(BigDecimal.valueOf(request.quantity()))
        );
        return new CartResponse(1L, userEmail, false, List.of(item), item.subtotal(), request.quantity());
    }

    @Override
    public CartResponse updateItem(String userEmail, Long bookId, CartItemRequest request) {
        return addItem(userEmail, request);
    }

    @Override
    public CartResponse removeItem(String userEmail, Long bookId) {
        return emptyCart(userEmail);
    }

    @Override
    public CartResponse clearCart(String userEmail) {
        return emptyCart(userEmail);
    }

    private CartResponse emptyCart(String userEmail) {
        return new CartResponse(1L, userEmail, false, List.of(), BigDecimal.ZERO, 0);
    }
}

