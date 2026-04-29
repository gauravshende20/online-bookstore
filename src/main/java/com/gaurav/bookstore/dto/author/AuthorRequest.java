package com.gaurav.bookstore.dto.author;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
        @NotBlank @Size(max = 120) String name,
        @Size(max = 1000) String biography
) {
}

