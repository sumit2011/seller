package com.catalog.order.repository;

import com.catalog.order.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Repository for OrderItem entity
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {

    /**
     * Find all order items by order ID
     */
    List<OrderItem> findByOrderId(UUID orderId);

    /**
     * Find order items by product ID
     */
    List<OrderItem> findByProductId(UUID productId);

    /**
     * Count order items by order ID
     */
    long countByOrderId(UUID orderId);

    /**
     * Delete all order items by order ID
     */
    void deleteByOrderId(UUID orderId);
}
