package com.catalog.seller.controller;

import com.catalog.common.dto.ApiResponse;
import com.catalog.common.dto.PageResponse;
import com.catalog.seller.dto.SellerRequest;
import com.catalog.seller.dto.SellerResponse;
import com.catalog.seller.dto.SellerUpdateRequest;
import com.catalog.seller.service.SellerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * REST controller for seller operations
 */
@Tag(name = "Seller", description = "Seller management APIs")
@RestController
@RequestMapping("/api/v1/seller")
@RequiredArgsConstructor
public class SellerController {

    private final SellerService sellerService;

    @Operation(summary = "Create a new seller")
    @PostMapping
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> createSeller(
            @Parameter(description = "User ID from JWT token") @RequestHeader("X-User-Id") UUID userId,
            @Valid @RequestBody SellerRequest request) {
        SellerResponse response = sellerService.createSeller(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Seller created successfully"));
    }

    @Operation(summary = "Get seller by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> getSellerById(
            @Parameter(description = "Seller ID") @PathVariable UUID id) {
        SellerResponse response = sellerService.getSellerById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get seller by user ID")
    @GetMapping("/user/{userId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> getSellerByUserId(
            @Parameter(description = "User ID") @PathVariable UUID userId) {
        SellerResponse response = sellerService.getSellerByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get current seller profile")
    @GetMapping("/me")
    @PreAuthorize("hasRole('SELLER')")
    public ResponseEntity<ApiResponse<SellerResponse>> getCurrentSeller(
            @Parameter(description = "User ID from JWT token") @RequestHeader("X-User-Id") UUID userId) {
        SellerResponse response = sellerService.getSellerByUserId(userId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Update seller")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> updateSeller(
            @Parameter(description = "Seller ID") @PathVariable UUID id,
            @Valid @RequestBody SellerUpdateRequest request) {
        SellerResponse response = sellerService.updateSeller(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Seller updated successfully"));
    }

    @Operation(summary = "Delete seller")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteSeller(
            @Parameter(description = "Seller ID") @PathVariable UUID id) {
        sellerService.deleteSeller(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Seller deleted successfully"));
    }

    @Operation(summary = "Get all sellers with pagination")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<SellerResponse>>> getAllSellers(
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort by field") @RequestParam(defaultValue = "createdAt") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "DESC") String sortDirection) {
        PageResponse<SellerResponse> response = sellerService.getAllSellers(page, size, sortBy, sortDirection);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get active sellers")
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<PageResponse<SellerResponse>>> getActiveSellers(
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<SellerResponse> response = sellerService.getActiveSellers(page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Search sellers by business name")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PageResponse<SellerResponse>>> searchSellers(
            @Parameter(description = "Business name to search") @RequestParam String businessName,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<SellerResponse> response = sellerService.searchSellers(businessName, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Verify seller")
    @PostMapping("/{id}/verify")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> verifySeller(
            @Parameter(description = "Seller ID") @PathVariable UUID id) {
        SellerResponse response = sellerService.verifySeller(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Seller verified successfully"));
    }

    @Operation(summary = "Deactivate seller")
    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> deactivateSeller(
            @Parameter(description = "Seller ID") @PathVariable UUID id) {
        SellerResponse response = sellerService.deactivateSeller(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Seller deactivated successfully"));
    }

    @Operation(summary = "Activate seller")
    @PostMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<SellerResponse>> activateSeller(
            @Parameter(description = "Seller ID") @PathVariable UUID id) {
        SellerResponse response = sellerService.activateSeller(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Seller activated successfully"));
    }
}
