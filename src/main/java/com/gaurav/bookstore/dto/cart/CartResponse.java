package com.gaurav.bookstore.dto.cart;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.util.List;

@Schema(name = "CartResponse", description = "Shopping cart details")
public record CartResponse(
        @Schema(example = "1")
        Long id,
        @Schema(example = "customer@bookstore.com")
        String userEmail,
        @Schema(example = "false")
        boolean checkedOut,
        List<CartItemResponse> items,
        @Schema(example = "59.98")
        BigDecimal totalAmount,
        @Schema(example = "2")
        Integer totalItems
) {
}

