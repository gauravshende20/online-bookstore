package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.cart.CartItemRequest;
import com.gaurav.bookstore.dto.cart.CartResponse;

public interface CartService {

    CartResponse getCart(String userEmail);

    CartResponse addItem(String userEmail, CartItemRequest request);

    CartResponse updateItem(String userEmail, Long bookId, CartItemRequest request);

    CartResponse removeItem(String userEmail, Long bookId);

    CartResponse clearCart(String userEmail);
}

