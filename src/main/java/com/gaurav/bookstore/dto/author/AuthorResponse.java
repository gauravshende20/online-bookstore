package com.gaurav.bookstore.dto.author;

public record AuthorResponse(
        Long id,
        String name,
        String biography
) {
}

