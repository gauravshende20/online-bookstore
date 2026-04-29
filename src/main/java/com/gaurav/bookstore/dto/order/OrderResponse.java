package com.gaurav.bookstore.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Schema(name = "OrderResponse", description = "Order summary")
public record OrderResponse(
        @Schema(example = "1")
        Long id,
        @Schema(example = "ORD-20260428-0001")
        String orderNumber,
        @Schema(example = "customer@bookstore.com")
        String userEmail,
        @Schema(example = "PENDING")
        String status,
        @Schema(example = "59.98")
        BigDecimal totalAmount,
        @Schema(example = "221B Baker Street, London")
        String shippingAddress,
        @Schema(example = "221B Baker Street, London")
        String billingAddress,
        @Schema(description = "Order items")
        List<OrderItemResponse> items,
        Instant createdAt
) {
}

