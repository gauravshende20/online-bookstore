package com.gaurav.bookstore.dto.order;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "CheckoutRequest", description = "Order checkout request")
public record CheckoutRequest(
        @NotBlank
        @Schema(description = "Shipping address", example = "221B Baker Street, London")
        String shippingAddress,
        @Schema(description = "Billing address", example = "221B Baker Street, London")
        String billingAddress
) {
}

