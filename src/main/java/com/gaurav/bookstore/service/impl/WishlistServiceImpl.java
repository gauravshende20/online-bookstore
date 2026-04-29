package com.gaurav.bookstore.service.impl;

import com.gaurav.bookstore.dto.wishlist.WishlistItemRequest;
import com.gaurav.bookstore.dto.wishlist.WishlistItemResponse;
import com.gaurav.bookstore.dto.wishlist.WishlistResponse;
import com.gaurav.bookstore.service.WishlistService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class WishlistServiceImpl implements WishlistService {

    @Override
    public WishlistResponse getWishlist(String userEmail) {
        return new WishlistResponse(userEmail, 0, List.of());
    }

    @Override
    public WishlistResponse addItem(String userEmail, WishlistItemRequest request) {
        var item = new WishlistItemResponse(1L, request.bookId(), "Sample Book", BigDecimal.valueOf(45.00), "Sample Author", "Programming");
        return new WishlistResponse(userEmail, 1, List.of(item));
    }

    @Override
    public WishlistResponse removeItem(String userEmail, Long bookId) {
        return new WishlistResponse(userEmail, 0, List.of());
    }
}

