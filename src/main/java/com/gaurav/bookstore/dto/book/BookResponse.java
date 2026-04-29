package com.gaurav.bookstore.dto.book;

import java.math.BigDecimal;

public record BookResponse(
        Long id,
        String title,
        String isbn,
        String description,
        BigDecimal price,
        Integer stock,
        String authorName,
        String categoryName
) {
}

