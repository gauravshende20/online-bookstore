package com.gaurav.bookstore.dto.cart;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(name = "CartItemRequest", description = "Request to add or update a cart item")
public record CartItemRequest(
        @NotNull
        @Schema(description = "Book id to add to cart", example = "1001")
        Long bookId,
        @NotNull
        @Min(1)
        @Schema(description = "Desired quantity", example = "2")
        Integer quantity
) {
}

