package com.catalog.catalog.controller;

import com.catalog.common.dto.ApiResponse;
import com.catalog.common.dto.PageResponse;
import com.catalog.catalog.dto.StoreRequest;
import com.catalog.catalog.dto.StoreResponse;
import com.catalog.catalog.dto.StoreUpdateRequest;
import com.catalog.catalog.service.StoreService;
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
 * REST controller for store operations
 */
@Tag(name = "Store", description = "Store management APIs")
@RestController
@RequestMapping("/api/v1/store")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @Operation(summary = "Create a new store")
    @PostMapping
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> createStore(
            @Parameter(description = "Seller ID from JWT token") @RequestHeader("X-Seller-Id") UUID sellerId,
            @Valid @RequestBody StoreRequest request) {
        StoreResponse response = storeService.createStore(sellerId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Store created successfully"));
    }

    @Operation(summary = "Get store by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> getStoreById(
            @Parameter(description = "Store ID") @PathVariable UUID id) {
        StoreResponse response = storeService.getStoreById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get store by seller ID")
    @GetMapping("/seller/{sellerId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> getStoreBySellerId(
            @Parameter(description = "Seller ID") @PathVariable UUID sellerId) {
        StoreResponse response = storeService.getStoreBySellerId(sellerId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get store by slug (public)")
    @GetMapping("/slug/{slug}")
    public ResponseEntity<ApiResponse<StoreResponse>> getStoreBySlug(
            @Parameter(description = "Store slug") @PathVariable String slug) {
        StoreResponse response = storeService.getStoreBySlug(slug);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get current seller's store")
    @GetMapping("/me")
    @PreAuthorize("hasRole('SELLER')")
    public ResponseEntity<ApiResponse<StoreResponse>> getCurrentStore(
            @Parameter(description = "Seller ID from JWT token") @RequestHeader("X-Seller-Id") UUID sellerId) {
        StoreResponse response = storeService.getStoreBySellerId(sellerId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Update store")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> updateStore(
            @Parameter(description = "Store ID") @PathVariable UUID id,
            @Valid @RequestBody StoreUpdateRequest request) {
        StoreResponse response = storeService.updateStore(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Store updated successfully"));
    }

    @Operation(summary = "Delete store")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteStore(
            @Parameter(description = "Store ID") @PathVariable UUID id) {
        storeService.deleteStore(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Store deleted successfully"));
    }

    @Operation(summary = "Get all stores with pagination (admin)")
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<StoreResponse>>> getAllStores(
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size,
            @Parameter(description = "Sort by field") @RequestParam(defaultValue = "createdAt") String sortBy,
            @Parameter(description = "Sort direction") @RequestParam(defaultValue = "DESC") String sortDirection) {
        PageResponse<StoreResponse> response = storeService.getAllStores(page, size, sortBy, sortDirection);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get active stores")
    @GetMapping("/active")
    public ResponseEntity<ApiResponse<PageResponse<StoreResponse>>> getActiveStores(
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<StoreResponse> response = storeService.getActiveStores(page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get public stores")
    @GetMapping("/public")
    public ResponseEntity<ApiResponse<PageResponse<StoreResponse>>> getPublicStores(
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<StoreResponse> response = storeService.getPublicStores(page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Search stores by name")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PageResponse<StoreResponse>>> searchStores(
            @Parameter(description = "Store name to search") @RequestParam String name,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<StoreResponse> response = storeService.searchStores(name, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Deactivate store")
    @PostMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> deactivateStore(
            @Parameter(description = "Store ID") @PathVariable UUID id) {
        StoreResponse response = storeService.deactivateStore(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Store deactivated successfully"));
    }

    @Operation(summary = "Activate store")
    @PostMapping("/{id}/activate")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> activateStore(
            @Parameter(description = "Store ID") @PathVariable UUID id) {
        StoreResponse response = storeService.activateStore(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Store activated successfully"));
    }

    @Operation(summary = "Make store public")
    @PostMapping("/{id}/public")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> makeStorePublic(
            @Parameter(description = "Store ID") @PathVariable UUID id) {
        StoreResponse response = storeService.makeStorePublic(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Store made public successfully"));
    }

    @Operation(summary = "Make store private")
    @PostMapping("/{id}/private")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<StoreResponse>> makeStorePrivate(
            @Parameter(description = "Store ID") @PathVariable UUID id) {
        StoreResponse response = storeService.makeStorePrivate(id);
        return ResponseEntity.ok(ApiResponse.success(response, "Store made private successfully"));
    }
}
