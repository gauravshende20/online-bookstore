package com.gaurav.bookstore.dto.book;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.math.BigDecimal;

@Schema(name = "BookSearchRequest", description = "Book search, filtering, and pagination query")
public record BookSearchRequest(
        @Schema(description = "Keyword matched against title, description, or ISBN", example = "clean code")
        String keyword,
        @Schema(description = "Filter by author id", example = "1")
        Long authorId,
        @Schema(description = "Filter by category id", example = "2")
        Long categoryId,
        @DecimalMin(value = "0.0")
        @Schema(description = "Minimum book price", example = "10.00")
        BigDecimal minPrice,
        @DecimalMin(value = "0.0")
        @Schema(description = "Maximum book price", example = "50.00")
        BigDecimal maxPrice,
        @Min(0)
        @Schema(description = "Page number", example = "0", defaultValue = "0")
        Integer page,
        @Min(1)
        @Max(100)
        @Schema(description = "Page size", example = "10", defaultValue = "10")
        Integer size,
        @Schema(description = "Sort field", example = "title", defaultValue = "title")
        String sortBy,
        @Schema(description = "Sort direction", example = "asc", defaultValue = "asc")
        String sortDir
) {
}

