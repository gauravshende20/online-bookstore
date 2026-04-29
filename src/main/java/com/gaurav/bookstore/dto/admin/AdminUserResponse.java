package com.gaurav.bookstore.dto.admin;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

@Schema(name = "AdminUserResponse", description = "Administrative user listing item")
public record AdminUserResponse(
        @Schema(example = "1")
        Long id,
        @Schema(example = "Gaurav Sharma")
        String fullName,
        @Schema(example = "gaurav@example.com")
        String email,
        @Schema(example = "USER")
        String role,
        @Schema(example = "true")
        boolean enabled,
        Instant createdAt
) {
}

