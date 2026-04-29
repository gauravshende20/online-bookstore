package com.gaurav.bookstore.event;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

public record OrderPlacedEvent(
        Long orderId,
        String orderNumber,
        Long userId,
        String customerEmail,
        BigDecimal totalAmount,
        Instant placedAt,
        List<OrderItemPayload> items
) {
    public record OrderItemPayload(
            Long bookId,
            String title,
            Integer quantity,
            BigDecimal unitPrice
    ) {
    }
}

