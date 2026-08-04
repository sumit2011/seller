package com.catalog.product.controller;

import com.catalog.common.constant.ProductStatus;
import com.catalog.common.dto.ApiResponse;
import com.catalog.common.dto.PageResponse;
import com.catalog.product.dto.ProductRequest;
import com.catalog.product.dto.ProductResponse;
import com.catalog.product.dto.ProductUpdateRequest;
import com.catalog.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * REST controller for product operations
 */
@Tag(name = "Product", description = "Product management APIs")
@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "Create a new product")
    @PostMapping
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(
            @Parameter(description = "Store ID from JWT token") @RequestHeader("X-Store-Id") UUID storeId,
            @Valid @RequestBody ProductRequest request) {
        ProductResponse response = productService.createProduct(storeId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Product created successfully"));
    }

    @Operation(summary = "Get product by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(
            @Parameter(description = "Product ID") @PathVariable UUID id) {
        ProductResponse response = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get product by store ID and slug")
    @GetMapping("/store/{storeId}/slug/{slug}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductByStoreAndSlug(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Product slug") @PathVariable String slug) {
        ProductResponse response = productService.getProductByStoreAndSlug(storeId, slug);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get products by store ID")
    @GetMapping("/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getProductsByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ProductResponse> response = productService.getProductsByStoreId(storeId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get products by store ID and category ID")
    @GetMapping("/store/{storeId}/category/{categoryId}")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getProductsByStoreAndCategory(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Category ID") @PathVariable UUID categoryId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ProductResponse> response = productService.getProductsByStoreAndCategory(storeId, categoryId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get active products by store ID")
    @GetMapping("/store/{storeId}/active")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getActiveProductsByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ProductResponse> response = productService.getActiveProductsByStoreId(storeId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get featured products by store ID")
    @GetMapping("/store/{storeId}/featured")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getFeaturedProductsByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ProductResponse> response = productService.getFeaturedProductsByStoreId(storeId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Update product")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(
            @Parameter(description = "Product ID") @PathVariable UUID id,
            @Valid @RequestBody ProductUpdateRequest request) {
        ProductResponse response = productService.updateProduct(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Product updated successfully"));
    }

    @Operation(summary = "Delete product")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(
            @Parameter(description = "Product ID") @PathVariable UUID id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Product deleted successfully"));
    }

    @Operation(summary = "Search products by name or SKU")
    @GetMapping("/store/{storeId}/search")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> searchProducts(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Search query") @RequestParam String query,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ProductResponse> response = productService.searchProducts(storeId, query, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get products by price range")
    @GetMapping("/store/{storeId}/price-range")
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> getProductsByPriceRange(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Minimum price") @RequestParam BigDecimal minPrice,
            @Parameter(description = "Maximum price") @RequestParam BigDecimal maxPrice,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<ProductResponse> response = productService.getProductsByPriceRange(storeId, minPrice, maxPrice, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get low stock products")
    @GetMapping("/store/{storeId}/low-stock")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getLowStockProducts(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Quantity threshold") @RequestParam(defaultValue = "10") Integer threshold) {
        List<ProductResponse> response = productService.getLowStockProducts(storeId, threshold);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get product count by store ID")
    @GetMapping("/store/{storeId}/count")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> getProductCount(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        long count = productService.getProductCount(storeId);
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    @Operation(summary = "Update product status")
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProductStatus(
            @Parameter(description = "Product ID") @PathVariable UUID id,
            @Parameter(description = "Product status") @RequestParam ProductStatus status) {
        ProductResponse response = productService.updateProductStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success(response, "Product status updated successfully"));
    }

    @Operation(summary = "Update product quantity")
    @PatchMapping("/{id}/quantity")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProductQuantity(
            @Parameter(description = "Product ID") @PathVariable UUID id,
            @Parameter(description = "Product quantity") @RequestParam Integer quantity) {
        ProductResponse response = productService.updateProductQuantity(id, quantity);
        return ResponseEntity.ok(ApiResponse.success(response, "Product quantity updated successfully"));
    }
}
