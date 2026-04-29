package com.gaurav.bookstore.dto.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(name = "AdminDashboardResponse", description = "Administrative dashboard metrics")
public record AdminDashboardResponse(
        @Schema(example = "120")
        long totalUsers,
        @Schema(example = "340")
        long totalBooks,
        @Schema(example = "25")
        long totalOrders,
        @Schema(example = "5")
        long pendingOrders,
        @Schema(example = "12999.90")
        BigDecimal totalRevenue
) {
}

