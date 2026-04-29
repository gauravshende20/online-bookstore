package com.gaurav.bookstore.dto.cart;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(name = "CartItemResponse", description = "Cart item details")
public record CartItemResponse(
        @Schema(example = "1")
        Long id,
        @Schema(example = "1001")
        Long bookId,
        @Schema(example = "Domain-Driven Design")
        String title,
        @Schema(example = "2")
        Integer quantity,
        @Schema(example = "29.99")
        BigDecimal unitPrice,
        @Schema(example = "59.98")
        BigDecimal subtotal
) {
}

