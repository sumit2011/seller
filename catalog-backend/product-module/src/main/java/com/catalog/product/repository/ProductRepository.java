package com.catalog.product.repository;

import com.catalog.common.constant.ProductStatus;
import com.catalog.product.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository for Product entity
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

    /**
     * Find product by store ID and slug
     */
    Optional<Product> findByStoreIdAndSlug(UUID storeId, String slug);

    /**
     * Check if product exists by store ID and slug
     */
    boolean existsByStoreIdAndSlug(UUID storeId, String slug);

    /**
     * Find product by store ID and SKU
     */
    Optional<Product> findByStoreIdAndSku(UUID storeId, String sku);

    /**
     * Check if product exists by store ID and SKU
     */
    boolean existsByStoreIdAndSku(UUID storeId, String sku);

    /**
     * Find all products by store ID
     */
    Page<Product> findByStoreId(UUID storeId, Pageable pageable);

    /**
     * Find all products by store ID and category ID
     */
    Page<Product> findByStoreIdAndCategoryId(UUID storeId, UUID categoryId, Pageable pageable);

    /**
     * Find all active products by store ID
     */
    Page<Product> findByStoreIdAndStatus(UUID storeId, ProductStatus status, Pageable pageable);

    /**
     * Find all featured products by store ID
     */
    Page<Product> findByStoreIdAndIsFeaturedTrue(UUID storeId, Pageable pageable);

    /**
     * Find products by store ID and name containing (case-insensitive)
     */
    Page<Product> findByStoreIdAndNameContainingIgnoreCase(UUID storeId, String name, Pageable pageable);

    /**
     * Find products by store ID with price range
     */
    Page<Product> findByStoreIdAndPriceBetween(UUID storeId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

    /**
     * Find products by store ID with quantity less than threshold
     */
    List<Product> findByStoreIdAndQuantityLessThan(UUID storeId, Integer threshold);

    /**
     * Find products by store ID and status
     */
    Page<Product> findByStoreIdAndStatusOrderByCreatedAtDesc(UUID storeId, ProductStatus status, Pageable pageable);

    /**
     * Search products by name or SKU within a store
     */
    Page<Product> findByStoreIdAndNameContainingIgnoreCaseOrSkuContainingIgnoreCase(UUID storeId, String name, String sku, Pageable pageable);

    /**
     * Count products by store ID
     */
    long countByStoreId(UUID storeId);

    /**
     * Count products by store ID and status
     */
    long countByStoreIdAndStatus(UUID storeId, ProductStatus status);

    /**
     * Count products by category ID
     */
    long countByCategoryId(UUID categoryId);
}
