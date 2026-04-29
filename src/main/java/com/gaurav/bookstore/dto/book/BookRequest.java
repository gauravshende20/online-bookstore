package com.gaurav.bookstore.dto.book;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record BookRequest(
        @NotBlank @Size(max = 150) String title,
        @NotBlank @Size(max = 20) String isbn,
        @Size(max = 2000) String description,
        @NotNull @DecimalMin("0.0") BigDecimal price,
        @NotNull @PositiveOrZero Integer stock,
        @NotNull Long authorId,
        @NotNull Long categoryId
) {
}

