package com.catalog.catalog.repository;

import com.catalog.catalog.entity.Store;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository for Store entity
 */
@Repository
public interface StoreRepository extends JpaRepository<Store, UUID> {

    /**
     * Find store by seller ID
     */
    Optional<Store> findBySellerId(UUID sellerId);

    /**
     * Check if store exists by seller ID
     */
    boolean existsBySellerId(UUID sellerId);

    /**
     * Find store by slug
     */
    Optional<Store> findBySlug(String slug);

    /**
     * Check if store exists by slug
     */
    boolean existsBySlug(String slug);

    /**
     * Find store by custom domain
     */
    Optional<Store> findByCustomDomain(String customDomain);

    /**
     * Find all active stores
     */
    Page<Store> findByIsActiveTrue(Pageable pageable);

    /**
     * Find all public stores
     */
    Page<Store> findByIsPublicTrue(Pageable pageable);

    /**
     * Find active and public stores
     */
    Page<Store> findByIsActiveTrueAndIsPublicTrue(Pageable pageable);

    /**
     * Find stores by name containing (case-insensitive)
     */
    Page<Store> findByNameContainingIgnoreCase(String name, Pageable pageable);

    /**
     * Find stores by seller ID
     */
    Page<Store> findBySellerId(UUID sellerId, Pageable pageable);
}
