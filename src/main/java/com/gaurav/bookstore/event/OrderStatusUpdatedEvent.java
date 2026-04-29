package com.gaurav.bookstore.event;

import java.time.Instant;

public record OrderStatusUpdatedEvent(
        Long orderId,
        String orderNumber,
        String previousStatus,
        String currentStatus,
        Instant updatedAt,
        String updatedBy
) {
}

