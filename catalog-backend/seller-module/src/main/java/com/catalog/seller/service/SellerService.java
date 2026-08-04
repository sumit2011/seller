package com.catalog.seller.service;

import com.catalog.common.dto.PageResponse;
import com.catalog.common.exception.ResourceNotFoundException;
import com.catalog.seller.dto.SellerRequest;
import com.catalog.seller.dto.SellerResponse;
import com.catalog.seller.dto.SellerUpdateRequest;
import com.catalog.seller.entity.Seller;
import com.catalog.seller.exception.SellerAlreadyExistsException;
import com.catalog.seller.exception.SellerNotFoundException;
import com.catalog.seller.mapper.SellerMapper;
import com.catalog.seller.repository.SellerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

/**
 * Service for seller operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SellerService {

    private final SellerRepository sellerRepository;
    private final SellerMapper sellerMapper;

    /**
     * Create a new seller
     */
    @Transactional
    public SellerResponse createSeller(UUID userId, SellerRequest request) {
        log.info("Creating seller for user ID: {}", userId);

        // Check if seller already exists for this user
        if (sellerRepository.existsByUserId(userId)) {
            throw new SellerAlreadyExistsException(userId.toString());
        }

        Seller seller = sellerMapper.toEntity(request);
        seller.setUserId(userId);
        seller.setIsActive(true);
        seller.setIsVerified(false);

        Seller savedSeller = sellerRepository.save(seller);
        log.info("Seller created successfully with ID: {}", savedSeller.getId());

        return sellerMapper.toResponse(savedSeller);
    }

    /**
     * Get seller by ID
     */
    @Transactional(readOnly = true)
    public SellerResponse getSellerById(UUID id) {
        log.info("Fetching seller with ID: {}", id);

        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException(id));

        return sellerMapper.toResponse(seller);
    }

    /**
     * Get seller by user ID
     */
    @Transactional(readOnly = true)
    public SellerResponse getSellerByUserId(UUID userId) {
        log.info("Fetching seller for user ID: {}", userId);

        Seller seller = sellerRepository.findByUserId(userId)
                .orElseThrow(() -> new SellerNotFoundException(userId, true));

        return sellerMapper.toResponse(seller);
    }

    /**
     * Update seller
     */
    @Transactional
    public SellerResponse updateSeller(UUID id, SellerUpdateRequest request) {
        log.info("Updating seller with ID: {}", id);

        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException(id));

        sellerMapper.updateEntityFromDto(request, seller);
        Seller updatedSeller = sellerRepository.save(seller);

        log.info("Seller updated successfully with ID: {}", updatedSeller.getId());
        return sellerMapper.toResponse(updatedSeller);
    }

    /**
     * Delete seller
     */
    @Transactional
    public void deleteSeller(UUID id) {
        log.info("Deleting seller with ID: {}", id);

        if (!sellerRepository.existsById(id)) {
            throw new SellerNotFoundException(id);
        }

        sellerRepository.deleteById(id);
        log.info("Seller deleted successfully with ID: {}", id);
    }

    /**
     * Get all sellers with pagination
     */
    @Transactional(readOnly = true)
    public PageResponse<SellerResponse> getAllSellers(int page, int size, String sortBy, String sortDirection) {
        log.info("Fetching all sellers - page: {}, size: {}", page, size);

        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Seller> sellerPage = sellerRepository.findAll(pageable);

        return PageResponse.of(
                sellerPage.getContent().stream()
                        .map(sellerMapper::toResponse)
                        .toList(),
                sellerPage.getNumber(),
                sellerPage.getSize(),
                sellerPage.getTotalElements(),
                sellerPage.getTotalPages(),
                sellerPage.isFirst(),
                sellerPage.isLast()
        );
    }

    /**
     * Get active sellers with pagination
     */
    @Transactional(readOnly = true)
    public PageResponse<SellerResponse> getActiveSellers(int page, int size) {
        log.info("Fetching active sellers - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("businessName").ascending());
        Page<Seller> sellerPage = sellerRepository.findByIsActiveTrue(pageable);

        return PageResponse.of(
                sellerPage.getContent().stream()
                        .map(sellerMapper::toResponse)
                        .toList(),
                sellerPage.getNumber(),
                sellerPage.getSize(),
                sellerPage.getTotalElements(),
                sellerPage.getTotalPages(),
                sellerPage.isFirst(),
                sellerPage.isLast()
        );
    }

    /**
     * Search sellers by business name
     */
    @Transactional(readOnly = true)
    public PageResponse<SellerResponse> searchSellers(String businessName, int page, int size) {
        log.info("Searching sellers by business name: {}", businessName);

        Pageable pageable = PageRequest.of(page, size, Sort.by("businessName").ascending());
        Page<Seller> sellerPage = sellerRepository.findByBusinessNameContainingIgnoreCase(businessName, pageable);

        return PageResponse.of(
                sellerPage.getContent().stream()
                        .map(sellerMapper::toResponse)
                        .toList(),
                sellerPage.getNumber(),
                sellerPage.getSize(),
                sellerPage.getTotalElements(),
                sellerPage.getTotalPages(),
                sellerPage.isFirst(),
                sellerPage.isLast()
        );
    }

    /**
     * Verify seller
     */
    @Transactional
    public SellerResponse verifySeller(UUID id) {
        log.info("Verifying seller with ID: {}", id);

        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException(id));

        seller.setIsVerified(true);
        seller.setVerificationDate(Instant.now());
        Seller updatedSeller = sellerRepository.save(seller);

        log.info("Seller verified successfully with ID: {}", updatedSeller.getId());
        return sellerMapper.toResponse(updatedSeller);
    }

    /**
     * Deactivate seller
     */
    @Transactional
    public SellerResponse deactivateSeller(UUID id) {
        log.info("Deactivating seller with ID: {}", id);

        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException(id));

        seller.setIsActive(false);
        Seller updatedSeller = sellerRepository.save(seller);

        log.info("Seller deactivated successfully with ID: {}", updatedSeller.getId());
        return sellerMapper.toResponse(updatedSeller);
    }

    /**
     * Activate seller
     */
    @Transactional
    public SellerResponse activateSeller(UUID id) {
        log.info("Activating seller with ID: {}", id);

        Seller seller = sellerRepository.findById(id)
                .orElseThrow(() -> new SellerNotFoundException(id));

        seller.setIsActive(true);
        Seller updatedSeller = sellerRepository.save(seller);

        log.info("Seller activated successfully with ID: {}", updatedSeller.getId());
        return sellerMapper.toResponse(updatedSeller);
    }
}
