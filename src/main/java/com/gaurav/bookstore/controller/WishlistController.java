package com.gaurav.bookstore.controller;

import com.gaurav.bookstore.dto.common.ApiResponse;
import com.gaurav.bookstore.dto.wishlist.WishlistItemRequest;
import com.gaurav.bookstore.dto.wishlist.WishlistResponse;
import com.gaurav.bookstore.service.WishlistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/wishlist")
@RequiredArgsConstructor
@Tag(name = "Wishlist", description = "Wishlist operations")
@PreAuthorize("hasAnyRole('USER','ADMIN')")
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping
    @Operation(summary = "Get current user's wishlist")
    public ResponseEntity<ApiResponse<WishlistResponse>> getWishlist(@AuthenticationPrincipal UserDetails userDetails) {
        return ResponseEntity.ok(ApiResponse.success("Wishlist fetched successfully", wishlistService.getWishlist(userDetails.getUsername())));
    }

    @PostMapping
    @Operation(summary = "Add a book to wishlist")
    public ResponseEntity<ApiResponse<WishlistResponse>> addItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody WishlistItemRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.success("Book added to wishlist", wishlistService.addItem(userDetails.getUsername(), request)));
    }

    @DeleteMapping("/{bookId}")
    @Operation(summary = "Remove a book from wishlist")
    public ResponseEntity<ApiResponse<WishlistResponse>> removeItem(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long bookId
    ) {
        return ResponseEntity.ok(ApiResponse.success("Book removed from wishlist", wishlistService.removeItem(userDetails.getUsername(), bookId)));
    }
}

