package com.gaurav.bookstore.service;

import com.gaurav.bookstore.dto.wishlist.WishlistItemRequest;
import com.gaurav.bookstore.dto.wishlist.WishlistResponse;

public interface WishlistService {

    WishlistResponse getWishlist(String userEmail);

    WishlistResponse addItem(String userEmail, WishlistItemRequest request);

    WishlistResponse removeItem(String userEmail, Long bookId);
}

