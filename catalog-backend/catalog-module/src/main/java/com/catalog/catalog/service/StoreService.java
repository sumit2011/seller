package com.catalog.catalog.service;

import com.catalog.common.dto.PageResponse;
import com.catalog.catalog.dto.StoreRequest;
import com.catalog.catalog.dto.StoreResponse;
import com.catalog.catalog.dto.StoreUpdateRequest;
import com.catalog.catalog.entity.Store;
import com.catalog.catalog.exception.StoreAlreadyExistsException;
import com.catalog.catalog.exception.StoreNotFoundException;
import com.catalog.catalog.mapper.StoreMapper;
import com.catalog.catalog.repository.StoreRepository;
import com.catalog.common.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * Service for store operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StoreService {

    private final StoreRepository storeRepository;
    private final StoreMapper storeMapper;
    private final SlugUtil slugUtil;

    /**
     * Create a new store
     */
    @Transactional
    public StoreResponse createStore(UUID sellerId, StoreRequest request) {
        log.info("Creating store for seller ID: {}", sellerId);

        // Check if store already exists for this seller
        if (storeRepository.existsBySellerId(sellerId)) {
            throw new StoreAlreadyExistsException(sellerId);
        }

        // Check if slug already exists
        if (storeRepository.existsBySlug(request.slug())) {
            throw new StoreAlreadyExistsException(request.slug(), true);
        }

        Store store = storeMapper.toEntity(request);
        store.setSellerId(sellerId);
        store.setIsActive(true);
        store.setIsPublic(true);

        Store savedStore = storeRepository.save(store);
        log.info("Store created successfully with ID: {}", savedStore.getId());

        return storeMapper.toResponse(savedStore);
    }

    /**
     * Get store by ID
     */
    @Transactional(readOnly = true)
    public StoreResponse getStoreById(UUID id) {
        log.info("Fetching store with ID: {}", id);

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreNotFoundException(id));

        return storeMapper.toResponse(store);
    }

    /**
     * Get store by seller ID
     */
    @Transactional(readOnly = true)
    public StoreResponse getStoreBySellerId(UUID sellerId) {
        log.info("Fetching store for seller ID: {}", sellerId);

        Store store = storeRepository.findBySellerId(sellerId)
                .orElseThrow(() -> new StoreNotFoundException("sellerId", sellerId));

        return storeMapper.toResponse(store);
    }

    /**
     * Get store by slug (public endpoint)
     */
    @Transactional(readOnly = true)
    public StoreResponse getStoreBySlug(String slug) {
        log.info("Fetching store with slug: {}", slug);

        Store store = storeRepository.findBySlug(slug)
                .orElseThrow(() -> new StoreNotFoundException(slug));

        return storeMapper.toResponse(store);
    }

    /**
     * Update store
     */
    @Transactional
    public StoreResponse updateStore(UUID id, StoreUpdateRequest request) {
        log.info("Updating store with ID: {}", id);

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreNotFoundException(id));

        storeMapper.updateEntityFromDto(request, store);
        Store updatedStore = storeRepository.save(store);

        log.info("Store updated successfully with ID: {}", updatedStore.getId());
        return storeMapper.toResponse(updatedStore);
    }

    /**
     * Delete store
     */
    @Transactional
    public void deleteStore(UUID id) {
        log.info("Deleting store with ID: {}", id);

        if (!storeRepository.existsById(id)) {
            throw new StoreNotFoundException(id);
        }

        storeRepository.deleteById(id);
        log.info("Store deleted successfully with ID: {}", id);
    }

    /**
     * Get all stores with pagination (admin only)
     */
    @Transactional(readOnly = true)
    public PageResponse<StoreResponse> getAllStores(int page, int size, String sortBy, String sortDirection) {
        log.info("Fetching all stores - page: {}, size: {}", page, size);

        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Store> storePage = storeRepository.findAll(pageable);

        return PageResponse.of(
                storePage.getContent().stream()
                        .map(storeMapper::toResponse)
                        .toList(),
                storePage.getNumber(),
                storePage.getSize(),
                storePage.getTotalElements(),
                storePage.getTotalPages(),
                storePage.isFirst(),
                storePage.isLast()
        );
    }

    /**
     * Get active stores
     */
    @Transactional(readOnly = true)
    public PageResponse<StoreResponse> getActiveStores(int page, int size) {
        log.info("Fetching active stores - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Store> storePage = storeRepository.findByIsActiveTrue(pageable);

        return PageResponse.of(
                storePage.getContent().stream()
                        .map(storeMapper::toResponse)
                        .toList(),
                storePage.getNumber(),
                storePage.getSize(),
                storePage.getTotalElements(),
                storePage.getTotalPages(),
                storePage.isFirst(),
                storePage.isLast()
        );
    }

    /**
     * Get public stores
     */
    @Transactional(readOnly = true)
    public PageResponse<StoreResponse> getPublicStores(int page, int size) {
        log.info("Fetching public stores - page: {}, size: {}", page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Store> storePage = storeRepository.findByIsPublicTrue(pageable);

        return PageResponse.of(
                storePage.getContent().stream()
                        .map(storeMapper::toResponse)
                        .toList(),
                storePage.getNumber(),
                storePage.getSize(),
                storePage.getTotalElements(),
                storePage.getTotalPages(),
                storePage.isFirst(),
                storePage.isLast()
        );
    }

    /**
     * Search stores by name
     */
    @Transactional(readOnly = true)
    public PageResponse<StoreResponse> searchStores(String name, int page, int size) {
        log.info("Searching stores by name: {}", name);

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Store> storePage = storeRepository.findByNameContainingIgnoreCase(name, pageable);

        return PageResponse.of(
                storePage.getContent().stream()
                        .map(storeMapper::toResponse)
                        .toList(),
                storePage.getNumber(),
                storePage.getSize(),
                storePage.getTotalElements(),
                storePage.getTotalPages(),
                storePage.isFirst(),
                storePage.isLast()
        );
    }

    /**
     * Deactivate store
     */
    @Transactional
    public StoreResponse deactivateStore(UUID id) {
        log.info("Deactivating store with ID: {}", id);

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreNotFoundException(id));

        store.setIsActive(false);
        Store updatedStore = storeRepository.save(store);

        log.info("Store deactivated successfully with ID: {}", updatedStore.getId());
        return storeMapper.toResponse(updatedStore);
    }

    /**
     * Activate store
     */
    @Transactional
    public StoreResponse activateStore(UUID id) {
        log.info("Activating store with ID: {}", id);

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreNotFoundException(id));

        store.setIsActive(true);
        Store updatedStore = storeRepository.save(store);

        log.info("Store activated successfully with ID: {}", updatedStore.getId());
        return storeMapper.toResponse(updatedStore);
    }

    /**
     * Make store public
     */
    @Transactional
    public StoreResponse makeStorePublic(UUID id) {
        log.info("Making store public with ID: {}", id);

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreNotFoundException(id));

        store.setIsPublic(true);
        Store updatedStore = storeRepository.save(store);

        log.info("Store made public successfully with ID: {}", updatedStore.getId());
        return storeMapper.toResponse(updatedStore);
    }

    /**
     * Make store private
     */
    @Transactional
    public StoreResponse makeStorePrivate(UUID id) {
        log.info("Making store private with ID: {}", id);

        Store store = storeRepository.findById(id)
                .orElseThrow(() -> new StoreNotFoundException(id));

        store.setIsPublic(false);
        Store updatedStore = storeRepository.save(store);

        log.info("Store made private successfully with ID: {}", updatedStore.getId());
        return storeMapper.toResponse(updatedStore);
    }
}
