package com.catalog.order.controller;

import com.catalog.common.constant.OrderStatus;
import com.catalog.common.dto.ApiResponse;
import com.catalog.common.dto.PageResponse;
import com.catalog.order.dto.OrderRequest;
import com.catalog.order.dto.OrderResponse;
import com.catalog.order.dto.OrderUpdateRequest;
import com.catalog.order.service.OrderService;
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
import java.util.UUID;

/**
 * REST controller for order operations
 */
@Tag(name = "Order", description = "Order management APIs")
@RestController
@RequestMapping("/api/v1/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "Create a new order")
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder(
            @Parameter(description = "Store ID from JWT token") @RequestHeader("X-Store-Id") UUID storeId,
            @Valid @RequestBody OrderRequest request) {
        OrderResponse response = orderService.createOrder(storeId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(response, "Order created successfully"));
    }

    @Operation(summary = "Get order by ID")
    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderById(
            @Parameter(description = "Order ID") @PathVariable UUID id) {
        OrderResponse response = orderService.getOrderById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get order by store ID and order number")
    @GetMapping("/store/{storeId}/number/{orderNumber}")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderByStoreAndNumber(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Order number") @PathVariable String orderNumber) {
        OrderResponse response = orderService.getOrderByStoreAndNumber(storeId, orderNumber);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get orders by store ID")
    @GetMapping("/store/{storeId}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getOrdersByStoreId(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<OrderResponse> response = orderService.getOrdersByStoreId(storeId, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get orders by store ID and status")
    @GetMapping("/store/{storeId}/status/{status}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getOrdersByStoreIdAndStatus(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Order status") @PathVariable OrderStatus status,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<OrderResponse> response = orderService.getOrdersByStoreIdAndStatus(storeId, status, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Update order")
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrder(
            @Parameter(description = "Order ID") @PathVariable UUID id,
            @Valid @RequestBody OrderUpdateRequest request) {
        OrderResponse response = orderService.updateOrder(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Order updated successfully"));
    }

    @Operation(summary = "Update order status")
    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatus(
            @Parameter(description = "Order ID") @PathVariable UUID id,
            @Parameter(description = "Order status") @RequestParam OrderStatus status) {
        OrderResponse response = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success(response, "Order status updated successfully"));
    }

    @Operation(summary = "Delete order")
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(
            @Parameter(description = "Order ID") @PathVariable UUID id) {
        orderService.deleteOrder(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Order deleted successfully"));
    }

    @Operation(summary = "Search orders by customer name")
    @GetMapping("/store/{storeId}/search")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> searchOrdersByCustomerName(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Customer name to search") @RequestParam String customerName,
            @Parameter(description = "Page number") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size") @RequestParam(defaultValue = "20") int size) {
        PageResponse<OrderResponse> response = orderService.searchOrdersByCustomerName(storeId, customerName, page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @Operation(summary = "Get order count by store ID")
    @GetMapping("/store/{storeId}/count")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> getOrderCount(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        long count = orderService.getOrderCount(storeId);
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    @Operation(summary = "Get order count by store ID and status")
    @GetMapping("/store/{storeId}/count/status/{status}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Long>> getOrderCountByStatus(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Order status") @PathVariable OrderStatus status) {
        long count = orderService.getOrderCountByStatus(storeId, status);
        return ResponseEntity.ok(ApiResponse.success(count));
    }

    @Operation(summary = "Get total revenue by store ID")
    @GetMapping("/store/{storeId}/revenue")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BigDecimal>> getTotalRevenue(
            @Parameter(description = "Store ID") @PathVariable UUID storeId) {
        BigDecimal revenue = orderService.getTotalRevenue(storeId);
        return ResponseEntity.ok(ApiResponse.success(revenue));
    }

    @Operation(summary = "Get total revenue by store ID and status")
    @GetMapping("/store/{storeId}/revenue/status/{status}")
    @PreAuthorize("hasRole('SELLER') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<BigDecimal>> getTotalRevenueByStatus(
            @Parameter(description = "Store ID") @PathVariable UUID storeId,
            @Parameter(description = "Order status") @PathVariable OrderStatus status) {
        BigDecimal revenue = orderService.getTotalRevenueByStatus(storeId, status);
        return ResponseEntity.ok(ApiResponse.success(revenue));
    }
}
