package com.gaurav.bookstore.dto.wishlist;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(name = "WishlistResponse", description = "User wishlist")
public record WishlistResponse(
        @Schema(example = "customer@bookstore.com")
        String userEmail,
        @Schema(example = "3")
        int totalItems,
        List<WishlistItemResponse> items
) {
}

