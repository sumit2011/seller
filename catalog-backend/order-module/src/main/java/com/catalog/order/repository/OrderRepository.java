package com.catalog.order.repository;

import com.catalog.common.constant.OrderStatus;
import com.catalog.order.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository for Order entity
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, UUID> {

    /**
     * Find order by store ID and order number
     */
    Optional<Order> findByStoreIdAndOrderNumber(UUID storeId, String orderNumber);

    /**
     * Check if order exists by store ID and order number
     */
    boolean existsByStoreIdAndOrderNumber(UUID storeId, String orderNumber);

    /**
     * Find all orders by store ID
     */
    Page<Order> findByStoreId(UUID storeId, Pageable pageable);

    /**
     * Find all orders by store ID and status
     */
    Page<Order> findByStoreIdAndStatus(UUID storeId, OrderStatus status, Pageable pageable);

    /**
     * Find all orders by store ID and customer email
     */
    Page<Order> findByStoreIdAndCustomerEmail(UUID storeId, String customerEmail, Pageable pageable);

    /**
     * Find orders by store ID with total amount range
     */
    Page<Order> findByStoreIdAndTotalAmountBetween(UUID storeId, BigDecimal minAmount, BigDecimal maxAmount, Pageable pageable);

    /**
     * Find orders by customer name containing (case-insensitive) within a store
     */
    Page<Order> findByStoreIdAndCustomerNameContainingIgnoreCase(UUID storeId, String customerName, Pageable pageable);

    /**
     * Find orders by store ID ordered by creation date
     */
    Page<Order> findByStoreIdOrderByCreatedAtDesc(UUID storeId, Pageable pageable);

    /**
     * Count orders by store ID
     */
    long countByStoreId(UUID storeId);

    /**
     * Count orders by store ID and status
     */
    long countByStoreIdAndStatus(UUID storeId, OrderStatus status);

    /**
     * Sum total amount by store ID
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.storeId = :storeId")
    BigDecimal sumTotalAmountByStoreId(@Param("storeId") UUID storeId);

    /**
     * Sum total amount by store ID and status
     */
    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.storeId = :storeId AND o.status = :status")
    BigDecimal sumTotalAmountByStoreIdAndStatus(@Param("storeId") UUID storeId, @Param("status") OrderStatus status);
}
