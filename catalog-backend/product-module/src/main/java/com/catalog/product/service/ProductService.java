package com.catalog.product.service;

import com.catalog.common.constant.ProductStatus;
import com.catalog.common.dto.PageResponse;
import com.catalog.product.dto.ProductRequest;
import com.catalog.product.dto.ProductResponse;
import com.catalog.product.dto.ProductUpdateRequest;
import com.catalog.product.entity.Product;
import com.catalog.product.exception.ProductAlreadyExistsException;
import com.catalog.product.exception.ProductNotFoundException;
import com.catalog.product.mapper.ProductMapper;
import com.catalog.product.repository.ProductRepository;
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
 * Service for product operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    /**
     * Create a new product
     */
    @Transactional
    public ProductResponse createProduct(UUID storeId, ProductRequest request) {
        log.info("Creating product for store ID: {}", storeId);

        // Check if product already exists with same slug in the store
        if (productRepository.existsByStoreIdAndSlug(storeId, request.slug())) {
            throw new ProductAlreadyExistsException(storeId, request.slug());
        }

        // Check if product already exists with same SKU in the store
        if (productRepository.existsByStoreIdAndSku(storeId, request.sku())) {
            throw new ProductAlreadyExistsException(storeId, request.sku(), true);
        }

        // Validate category if provided
        if (request.categoryId() != null) {
            // Category validation would go here - check if category exists and belongs to store
            // For now, trusting the input
        }

        Product product = productMapper.toEntity(request);
        product.setStoreId(storeId);
        if (product.getStatus() == null) {
            product.setStatus(ProductStatus.ACTIVE);
        }

        Product savedProduct = productRepository.save(product);
        log.info("Product created successfully with ID: {}", savedProduct.getId());

        return productMapper.toResponse(savedProduct);
    }

    /**
     * Get product by ID
     */
    @Transactional(readOnly = true)
    public ProductResponse getProductById(UUID id) {
        log.info("Fetching product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return productMapper.toResponse(product);
    }

    /**
     * Get product by store ID and slug
     */
    @Transactional(readOnly = true)
    public ProductResponse getProductByStoreAndSlug(UUID storeId, String slug) {
        log.info("Fetching product for store ID: {} and slug: {}", storeId, slug);

        Product product = productRepository.findByStoreIdAndSlug(storeId, slug)
                .orElseThrow(() -> new ProductNotFoundException(storeId, slug));

        return productMapper.toResponse(product);
    }

    /**
     * Get products by store ID with pagination
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getProductsByStoreId(UUID storeId, int page, int size) {
        log.info("Fetching products for store ID: {} - page: {}, size: {}", storeId, page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> productPage = productRepository.findByStoreId(storeId, pageable);

        return PageResponse.of(
                productPage.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    /**
     * Get products by store ID and category ID
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getProductsByStoreAndCategory(UUID storeId, UUID categoryId, int page, int size) {
        log.info("Fetching products for store ID: {} and category ID: {}", storeId, categoryId);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> productPage = productRepository.findByStoreIdAndCategoryId(storeId, categoryId, pageable);

        return PageResponse.of(
                productPage.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    /**
     * Get active products by store ID
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getActiveProductsByStoreId(UUID storeId, int page, int size) {
        log.info("Fetching active products for store ID: {}", storeId);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> productPage = productRepository.findByStoreIdAndStatusOrderByCreatedAtDesc(storeId, ProductStatus.ACTIVE, pageable);

        return PageResponse.of(
                productPage.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    /**
     * Get featured products by store ID
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getFeaturedProductsByStoreId(UUID storeId, int page, int size) {
        log.info("Fetching featured products for store ID: {}", storeId);

        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        Page<Product> productPage = productRepository.findByStoreIdAndIsFeaturedTrue(storeId, pageable);

        return PageResponse.of(
                productPage.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    /**
     * Update product
     */
    @Transactional
    public ProductResponse updateProduct(UUID id, ProductUpdateRequest request) {
        log.info("Updating product with ID: {}", id);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        productMapper.updateEntityFromDto(request, product);
        Product updatedProduct = productRepository.save(product);

        log.info("Product updated successfully with ID: {}", updatedProduct.getId());
        return productMapper.toResponse(updatedProduct);
    }

    /**
     * Delete product
     */
    @Transactional
    public void deleteProduct(UUID id) {
        log.info("Deleting product with ID: {}", id);

        if (!productRepository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }

        productRepository.deleteById(id);
        log.info("Product deleted successfully with ID: {}", id);
    }

    /**
     * Search products by name or SKU within a store
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> searchProducts(UUID storeId, String query, int page, int size) {
        log.info("Searching products in store {} with query: {}", storeId, query);

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Product> productPage = productRepository.findByStoreIdAndNameContainingIgnoreCaseOrSkuContainingIgnoreCase(
                storeId, query, query, pageable);

        return PageResponse.of(
                productPage.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    /**
     * Get products by price range
     */
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> getProductsByPriceRange(UUID storeId, BigDecimal minPrice, BigDecimal maxPrice, int page, int size) {
        log.info("Fetching products in store {} with price range: {} - {}", storeId, minPrice, maxPrice);

        Pageable pageable = PageRequest.of(page, size, Sort.by("price").ascending());
        Page<Product> productPage = productRepository.findByStoreIdAndPriceBetween(storeId, minPrice, maxPrice, pageable);

        return PageResponse.of(
                productPage.getContent().stream()
                        .map(productMapper::toResponse)
                        .toList(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isFirst(),
                productPage.isLast()
        );
    }

    /**
     * Get low stock products
     */
    @Transactional(readOnly = true)
    public List<ProductResponse> getLowStockProducts(UUID storeId, Integer threshold) {
        log.info("Fetching low stock products for store ID: {} with threshold: {}", storeId, threshold);

        List<Product> products = productRepository.findByStoreIdAndQuantityLessThan(storeId, threshold);

        return products.stream()
                .map(productMapper::toResponse)
                .toList();
    }

    /**
     * Get product count by store ID
     */
    @Transactional(readOnly = true)
    public long getProductCount(UUID storeId) {
        return productRepository.countByStoreId(storeId);
    }

    /**
     * Get product count by store ID and status
     */
    @Transactional(readOnly = true)
    public long getProductCountByStatus(UUID storeId, ProductStatus status) {
        return productRepository.countByStoreIdAndStatus(storeId, status);
    }

    /**
     * Update product status
     */
    @Transactional
    public ProductResponse updateProductStatus(UUID id, ProductStatus status) {
        log.info("Updating product {} status to: {}", id, status);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setStatus(status);
        Product updatedProduct = productRepository.save(product);

        log.info("Product status updated successfully with ID: {}", updatedProduct.getId());
        return productMapper.toResponse(updatedProduct);
    }

    /**
     * Update product quantity
     */
    @Transactional
    public ProductResponse updateProductQuantity(UUID id, Integer quantity) {
        log.info("Updating product {} quantity to: {}", id, quantity);

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        product.setQuantity(quantity);
        Product updatedProduct = productRepository.save(product);

        log.info("Product quantity updated successfully with ID: {}", updatedProduct.getId());
        return productMapper.toResponse(updatedProduct);
    }
}
