package com.gaurav.bookstore.dto.wishlist;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(name = "WishlistItemRequest", description = "Request to add a book to wishlist")
public record WishlistItemRequest(
        @NotNull
        @Schema(description = "Book id", example = "1001")
        Long bookId
) {
}

