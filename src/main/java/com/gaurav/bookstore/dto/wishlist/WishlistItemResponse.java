package com.gaurav.bookstore.dto.wishlist;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(name = "WishlistItemResponse", description = "Wishlist entry")
public record WishlistItemResponse(
        @Schema(example = "1")
        Long id,
        @Schema(example = "1001")
        Long bookId,
        @Schema(example = "Effective Java")
        String title,
        @Schema(example = "45.00")
        BigDecimal price,
        @Schema(example = "Joshua Bloch")
        String authorName,
        @Schema(example = "Programming")
        String categoryName
) {
}

