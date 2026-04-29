package com.gaurav.bookstore.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "OrderStatusUpdateRequest", description = "Admin request to update an order status")
public record OrderStatusUpdateRequest(
        @NotBlank
        @Schema(description = "New order status", example = "SHIPPED")
        String status
) {
}

