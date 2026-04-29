package com.gaurav.bookstore.dto.common;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.Instant;

@Schema(name = "ApiResponse", description = "Standard API response wrapper")
public record ApiResponse<T>(
        @Schema(description = "Whether the request was successful", example = "true")
        boolean success,
        @Schema(description = "Human-readable response message", example = "Request processed successfully")
        String message,
        @Schema(description = "Timestamp when the response was generated")
        Instant timestamp,
        @Schema(description = "Payload returned by the API")
        T data
) {

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, Instant.now(), data);
    }

    public static <T> ApiResponse<T> failure(String message, T data) {
        return new ApiResponse<>(false, message, Instant.now(), data);
    }
}

