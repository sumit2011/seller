package com.catalog.category.controller;

import com.catalog.common.dto.ApiResponse;
import com.catalog.common.dto.PageResponse;
import com.catalog.category.dto.CategoryRequest;
import com.catalog.category.dto.CategoryResponse;
import com.catalog.category.dto.CategoryUpdateRequest;
import com.catalog.category.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * REST controller for category operations
 */
@Tag(name = "Category", description = "Category management APIs")
@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @Operation(summary = "Create a new category")
    @PostMapping
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory(
            @Parameter(description = "Store ID from JWT token") @RequestHeader("X-Store-Id") UUID storeId,
            @Valid @RequestBody CategoryRequest request) {
        CategoryResponse response = categoryService.createCategory(storeId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Category created successfully"));
    }

    @Operation(summary = "Get category by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryById(
            @Parameter(description = "Category ID") @PathVariable UUID id) {
        CategoryResponse response = categoryService.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get category by store ID and slug")
    @GetMapping("/store/{storeId}/slug/{slug}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryByStoreAndSlug(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Category slug") @PathVariable String slug) {
        CategoryResponse response = categoryService.getCategoryByStoreAndSlug(storeId, slug);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get all categories by store ID")
    @GetMapping("/store/{storeId}")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getCategoriesByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        List<CategoryResponse> response = categoryService.getCategoriesByStoreId(storeId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get active categories by store ID")
    @GetMapping("/store/{storeId}/active")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getActiveCategoriesByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        List<CategoryResponse> response = categoryService.getActiveCategoriesByStoreId(storeId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get categories by store ID with pagination")
    @GetMapping("/store/{storeId}/paginated")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<CategoryResponse>>> getCategoriesByStoreIdPaginated(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<CategoryResponse> response = categoryService.getCategoriesByStoreIdPaginated(storeId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get root categories by store ID")
    @GetMapping("/store/{storeId}/root")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getRootCategoriesByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        List<CategoryResponse> response = categoryService.getRootCategoriesByStoreId(storeId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get subcategories by parent ID")
    @GetMapping("/parent/{parentId}/subcategories")
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getSubcategoriesByParentId(
            @Parameter(description = "Parent category ID") @PathVariable UUID parentId) {
        List<CategoryResponse> response = categoryService.getSubcategoriesByParentId(parentId);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Update category")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(
            @Parameter(description = "Category ID") @PathVariable UUID id,
            @Valid @RequestBody CategoryUpdateRequest request) {
        CategoryResponse response = categoryService.updateCategory(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Category updated successfully"));
    }

    @Operation(summary = "Delete category")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteCategory(
            @Parameter(description = "Category ID") @PathVariable UUID id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Category deleted successfully"));
    }

    @Operation(summary = "Search categories by name within a store")
    @GetMapping("/store/{storeId}/search")
    public ResponseEntity<ApiResponse<PageResponse<CategoryResponse>>> searchCategories(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Category name to search") @RequestParam String name,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<CategoryResponse> response = categoryService.searchCategories(storeId, name, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get category count by store ID")
    @GetMapping("/store/{storeId}/count")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> getCategoryCount(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        long count = categoryService.getCategoryCount(storeId);
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    @Operation(summary = "Get active category count by store ID")
    @GetMapping("/store/{storeId}/count/active")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> getActiveCategoryCount(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        long count = categoryService.getActiveCategoryCount(storeId);
        return ResponseEntity.ok(ApiResponse.success(count));
    }
}
