package com.gaurav.bookstore.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(name = "OrderItemResponse", description = "Order item details")
public record OrderItemResponse(
        @Schema(example = "1")
        Long id,
        @Schema(example = "1001")
        Long bookId,
        @Schema(example = "Refactoring")
        String title,
        @Schema(example = "1")
        Integer quantity,
        @Schema(example = "39.99")
        BigDecimal unitPrice,
        @Schema(example = "39.99")
        BigDecimal subtotal
) {
}

