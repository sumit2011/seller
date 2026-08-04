package com.catalog.seller.repository;

import com.catalog.seller.entity.Seller;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

/**
 * Repository for Seller entity
 */
@Repository
public interface SellerRepository extends JpaRepository<Seller, UUID> {

    /**
     * Find seller by user ID
     */
    Optional<Seller> findByUserId(UUID userId);

    /**
     * Check if seller exists by user ID
     */
    boolean existsByUserId(UUID userId);

    /**
     * Find seller by business name (case-insensitive)
     */
    Optional<Seller> findByBusinessNameIgnoreCase(String businessName);

    /**
     * Find all active sellers
     */
    Page<Seller> findByIsActiveTrue(Pageable pageable);

    /**
     * Find all verified sellers
     */
    Page<Seller> findByIsVerifiedTrue(Pageable pageable);

    /**
     * Find sellers by business name containing (case-insensitive)
     */
    Page<Seller> findByBusinessNameContainingIgnoreCase(String businessName, Pageable pageable);

    /**
     * Find sellers by city
     */
    Page<Seller> findByCityIgnoreCase(String city, Pageable pageable);

    /**
     * Find sellers by country
     */
    Page<Seller> findByCountryIgnoreCase(String country, Pageable pageable);
}
