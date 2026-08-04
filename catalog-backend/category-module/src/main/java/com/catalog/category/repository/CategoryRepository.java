package com.catalog.category.repository;

import com.catalog.category.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Repository for Category entity
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

    /**
     * Find category by store ID and slug
     */
    Optional<Category> findByStoreIdAndSlug(UUID storeId, String slug);

    /**
     * Check if category exists by store ID and slug
     */
    boolean existsByStoreIdAndSlug(UUID storeId, String slug);

    /**
     * Find all categories by store ID
     */
    List<Category> findByStoreId(UUID storeId);

    /**
     * Find all categories by store ID with pagination
     */
    Page<Category> findByStoreId(UUID storeId, Pageable pageable);

    /**
     * Find all active categories by store ID
     */
    List<Category> findByStoreIdAndIsActiveTrueOrderByDisplayOrderAsc(UUID storeId);

    /**
     * Find all active categories by store ID with pagination
     */
    Page<Category> findByStoreIdAndIsActiveTrue(UUID storeId, Pageable pageable);

    /**
     * Find categories by parent ID
     */
    List<Category> findByParentId(UUID parentId);

    /**
     * Find root categories (no parent) by store ID
     */
    List<Category> findByStoreIdAndParentIdIsNullOrderByDisplayOrderAsc(UUID storeId);

    /**
     * Find categories by name containing (case-insensitive) within a store
     */
    Page<Category> findByStoreIdAndNameContainingIgnoreCase(UUID storeId, String name, Pageable pageable);

    /**
     * Count categories by store ID
     */
    long countByStoreId(UUID storeId);

    /**
     * Count active categories by store ID
     */
    long countByStoreIdAndIsActiveTrue(UUID storeId);
}
