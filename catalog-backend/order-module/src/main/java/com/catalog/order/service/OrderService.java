package com.catalog.order.service;

import com.catalog.common.constant.OrderStatus;
import com.catalog.common.dto.PageResponse;
import com.catalog.order.dto.OrderItemRequest;
import com.catalog.order.dto.OrderRequest;
import com.catalog.order.dto.OrderResponse;
import com.catalog.order.dto.OrderUpdateRequest;
import com.catalog.order.entity.Order;
import com.catalog.order.entity.OrderItem;
import com.catalog.order.exception.OrderAlreadyExistsException;
import com.catalog.order.exception.OrderNotFoundException;
import com.catalog.order.mapper.OrderMapper;
import com.catalog.order.repository.OrderItemRepository;
import com.catalog.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * Service for order operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderMapper orderMapper;

    /**
     * Create a new order
     */
    @Transactional
    public OrderResponse createOrder(UUID storeId, OrderRequest request) {
        log.info("Creating order for store ID: {}", storeId);

        // Generate unique order number
        String orderNumber = generateOrderNumber(storeId);

        // Check if order number already exists (shouldn't happen with proper generation)
        if (orderRepository.existsByStoreIdAndOrderNumber(storeId, orderNumber)) {
            throw new OrderAlreadyExistsException(storeId, orderNumber);
        }

        // Calculate totals
        BigDecimal subtotal = calculateSubtotal(request.items());
        BigDecimal totalAmount = subtotal
                .add(request.taxAmount() != null ? request.taxAmount() : BigDecimal.ZERO)
                .add(request.shippingAmount() != null ? request.shippingAmount() : BigDecimal.ZERO)
                .subtract(request.discountAmount() != null ? request.discountAmount() : BigDecimal.ZERO);

        // Create order
        Order order = orderMapper.toEntity(request);
        order.setStoreId(storeId);
        order.setOrderNumber(orderNumber);
        order.setSubtotal(subtotal);
        order.setTaxAmount(request.taxAmount() != null ? request.taxAmount() : BigDecimal.ZERO);
        order.setShippingAmount(request.shippingAmount() != null ? request.shippingAmount() : BigDecimal.ZERO);
        order.setDiscountAmount(request.discountAmount() != null ? request.discountAmount() : BigDecimal.ZERO);
        order.setTotalAmount(totalAmount);
        order.setStatus(OrderStatus.NEW);

        Order savedOrder = orderRepository.save(order);

        // Create order items
        List<OrderItem> orderItems = request.items().stream()
                .map(itemRequest -> {
                    OrderItem item = orderMapper.toItemEntity(itemRequest);
                    item.setOrderId(savedOrder.getId());
                    item.setTotalPrice(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
                    return item;
                })
                .toList();

        orderItemRepository.saveAll(orderItems);

        log.info("Order created successfully with ID: {} and order number: {}", savedOrder.getId(), orderNumber);

        // Build response with items
        OrderResponse response = orderMapper.toResponse(savedOrder);
        return new OrderResponse(
                response.id(),
                response.storeId(),
                response.orderNumber(),
                response.customerName(),
                response.customerEmail(),
                response.customerPhone(),
                response.shippingAddress(),
                response.city(),
                response.state(),
                response.country(),
                response.postalCode(),
                response.status(),
                response.subtotal(),
                response.taxAmount(),
                response.shippingAmount(),
                response.discountAmount(),
                response.totalAmount(),
                response.notes(),
                response.internalNotes(),
                orderMapper.toItemResponseList(orderItems),
                response.createdAt(),
                response.updatedAt()
        );
    }

    /**
     * Get order by ID
     */
    @Transactional(readOnly = true)
    public OrderResponse getOrderById(UUID id) {
        log.info("Fetching order with ID: {}", id);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        List<OrderItem> items = orderItemRepository.findByOrderId(id);

        OrderResponse response = orderMapper.toResponse(order);
        return new OrderResponse(
                response.id(),
                response.storeId(),
                response.orderNumber(),
                response.customerName(),
                response.customerEmail(),
                response.customerPhone(),
                response.shippingAddress(),
                response.city(),
                response.state(),
                response.country(),
                response.postalCode(),
                response.status(),
                response.subtotal(),
                response.taxAmount(),
                response.shippingAmount(),
                response.discountAmount(),
                response.totalAmount(),
                response.notes(),
                response.internalNotes(),
                orderMapper.toItemResponseList(items),
                response.createdAt(),
                response.updatedAt()
        );
    }

    /**
     * Get order by store ID and order number
     */
    @Transactional(readOnly = true)
    public OrderResponse getOrderByStoreAndNumber(UUID storeId, String orderNumber) {
        log.info("Fetching order for store ID: {} and order number: {}", storeId, orderNumber);

        Order order = orderRepository.findByStoreIdAndOrderNumber(storeId, orderNumber)
                .orElseThrow(() -> new OrderNotFoundException(storeId, orderNumber));

        List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());

        OrderResponse response = orderMapper.toResponse(order);
        return new OrderResponse(
                response.id(),
                response.storeId(),
                response.orderNumber(),
                response.customerName(),
                response.customerEmail(),
                response.customerPhone(),
                response.shippingAddress(),
                response.city(),
                response.state(),
                response.country(),
                response.postalCode(),
                response.status(),
                response.subtotal(),
                response.taxAmount(),
                response.shippingAmount(),
                response.discountAmount(),
                response.totalAmount(),
                response.notes(),
                response.internalNotes(),
                orderMapper.toItemResponseList(items),
                response.createdAt(),
                response.updatedAt()
        );
    }

    /**
     * Get orders by store ID with pagination
     */
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getOrdersByStoreId(UUID storeId, int page, int size) {
        log.info("Fetching orders for store ID: {} - page: {}, size: {}", storeId, page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByStoreIdOrderByCreatedAtDesc(storeId, pageable);

        return PageResponse.of(
                orderPage.getContent().stream()
                        .map(order -> {
                            List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());
                            OrderResponse response = orderMapper.toResponse(order);
                            return new OrderResponse(
                                    response.id(),
                                    response.storeId(),
                                    response.orderNumber(),
                                    response.customerName(),
                                    response.customerEmail(),
                                    response.customerPhone(),
                                    response.shippingAddress(),
                                    response.city(),
                                    response.state(),
                                    response.country(),
                                    response.postalCode(),
                                    response.status(),
                                    response.subtotal(),
                                    response.taxAmount(),
                                    response.shippingAmount(),
                                    response.discountAmount(),
                                    response.totalAmount(),
                                    response.notes(),
                                    response.internalNotes(),
                                    orderMapper.toItemResponseList(items),
                                    response.createdAt(),
                                    response.updatedAt()
                            );
                        })
                        .toList(),
                orderPage.getNumber(),
                orderPage.getSize(),
                orderPage.getTotalElements(),
                orderPage.getTotalPages(),
                orderPage.isFirst(),
                orderPage.isLast()
        );
    }

    /**
     * Get orders by store ID and statuswith pagination
     */
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getOrdersByStoreIdAndStatus(UUID storeId, OrderStatus status, int page, int size) {
        log.info("Fetching orders for store ID: {} and status: {}", storeId, status);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByStoreIdAndStatus(storeId, status, pageable);

        return PageResponse.of(
                orderPage.getContent().stream()
                        .map(order -> {
                            List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());
                            OrderResponse response = orderMapper.toResponse(order);
                            return new OrderResponse(
                                    response.id(),
                                    response.storeId(),
                                    response.orderNumber(),
                                    response.customerName(),
                                    response.customerEmail(),
                                    response.customerPhone(),
                                    response.shippingAddress(),
                                    response.city(),
                                    response.state(),
                                    response.country(),
                                    response.postalCode(),
                                    response.status(),
                                    response.subtotal(),
                                    response.taxAmount(),
                                    response.shippingAmount(),
                                    response.discountAmount(),
                                    response.totalAmount(),
                                    response.notes(),
                                    response.internalNotes(),
                                    orderMapper.toItemResponseList(items),
                                    response.createdAt(),
                                    response.updatedAt()
                            );
                        })
                        .toList(),
                orderPage.getNumber(),
                orderPage.getSize(),
                orderPage.getTotalElements(),
                orderPage.getTotalPages(),
                orderPage.isFirst(),
                orderPage.isLast()
        );
    }

    /**
     * Update order
     */
    @Transactional
    public OrderResponse updateOrder(UUID id, OrderUpdateRequest request) {
        log.info("Updating order with ID: {}", id);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        orderMapper.updateEntityFromDto(request, order);
        Order updatedOrder = orderRepository.save(order);

        log.info("Order updated successfully with ID: {}", updatedOrder.getId());
        return getOrderById(id);
    }

    /**
     * Update order status
     */
    @Transactional
    public OrderResponse updateOrderStatus(UUID id, OrderStatus status) {
        log.info("Updating order {} status to: {}", id, status);

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException(id));

        order.setStatus(status);
        Order updatedOrder = orderRepository.save(order);

        log.info("Order status updated successfully with ID: {}", updatedOrder.getId());
        return getOrderById(id);
    }

    /**
     * Delete order
     */
    @Transactional
    public void deleteOrder(UUID id) {
        log.info("Deleting order with ID: {}", id);

        if (!orderRepository.existsById(id)) {
            throw new OrderNotFoundException(id);
        }

        // Order items will be deleted automatically due to CASCADE
        orderRepository.deleteById(id);
        log.info("Order deleted successfully with ID: {}", id);
    }

    /**
     * Search orders by customer name within a store
     */
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> searchOrdersByCustomerName(UUID storeId, String customerName, int page, int size) {
        log.info("Searching orders in store {} by customer name: {}", storeId, customerName);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByStoreIdAndCustomerNameContainingIgnoreCase(storeId, customerName, pageable);

        return PageResponse.of(
                orderPage.getContent().stream()
                        .map(order -> {
                            List<OrderItem> items = orderItemRepository.findByOrderId(order.getId());
                            OrderResponse response = orderMapper.toResponse(order);
                            return new OrderResponse(
                                    response.id(),
                                    response.storeId(),
                                    response.orderNumber(),
                                    response.customerName(),
                                    response.customerEmail(),
                                    response.customerPhone(),
                                    response.shippingAddress(),
                                    response.city(),
                                    response.state(),
                                    response.country(),
                                    response.postalCode(),
                                    response.status(),
                                    response.subtotal(),
                                    response.taxAmount(),
                                    response.shippingAmount(),
                                    response.discountAmount(),
                                    response.totalAmount(),
                                    response.notes(),
                                    response.internalNotes(),
                                    orderMapper.toItemResponseList(items),
                                    response.createdAt(),
                                    response.updatedAt()
                            );
                        })
                        .toList(),
                orderPage.getNumber(),
                orderPage.getSize(),
                orderPage.getTotalElements(),
                orderPage.getTotalPages(),
                orderPage.isFirst(),
                orderPage.isLast()
        );
    }

    /**
     * Get order count by store ID
     */
    @Transactional(readOnly = true)
    public long getOrderCount(UUID storeId) {
        return orderRepository.countByStoreId(storeId);
    }

    /**
     * Get order count by store ID and status
     */
    @Transactional(readOnly = true)
    public long getOrderCountByStatus(UUID storeId, OrderStatus status) {
        return orderRepository.countByStoreIdAndStatus(storeId, status);
    }

    /**
     * Get total revenue by store ID
     */
    @Transactional(readOnly = true)
    public BigDecimal getTotalRevenue(UUID storeId) {
        BigDecimal revenue = orderRepository.sumTotalAmountByStoreId(storeId);
        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    /**
     * Get total revenue by store ID and status
     */
    @Transactional(readOnly = true)
    public BigDecimal getTotalRevenueByStatus(UUID storeId, OrderStatus status) {
        BigDecimal revenue = orderRepository.sumTotalAmountByStoreIdAndStatus(storeId, status);
        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    /**
     * Calculate subtotal from order items
     */
    private BigDecimal calculateSubtotal(List<OrderItemRequest> items) {
        return items.stream()
                .map(item -> item.unitPrice().multiply(BigDecimal.valueOf(item.quantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Generate unique order number
     */
    private String generateOrderNumber(UUID storeId) {
        // Simple implementation: ORD-{storeId}-{timestamp}
        // In production, use a more sophisticated sequence
        long timestamp = System.currentTimeMillis();
        return "ORD-" + storeId.toString().substring(0, 8) + "-" + timestamp;
    }
}
