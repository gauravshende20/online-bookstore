package com.gaurav.bookstore.dto.common;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(name = "PageResponse", description = "Paginated response payload")
public record PageResponse<T>(
        @Schema(description = "Current page number", example = "0")
        int page,
        @Schema(description = "Requested page size", example = "10")
        int size,
        @Schema(description = "Total records across all pages", example = "42")
        long totalElements,
        @Schema(description = "Total page count", example = "5")
        int totalPages,
        @Schema(description = "Content list")
        List<T> content
) {
}

