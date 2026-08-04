package com.catalog.category.service;

import com.catalog.common.dto.PageResponse;
import com.catalog.category.dto.CategoryRequest;
import com.catalog.category.dto.CategoryResponse;
import com.catalog.category.dto.CategoryUpdateRequest;
import com.catalog.category.entity.Category;
import com.catalog.category.exception.CategoryAlreadyExistsException;
import com.catalog.category.exception.CategoryException;
import com.catalog.category.exception.CategoryNotFoundException;
import com.catalog.category.mapper.CategoryMapper;
import com.catalog.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Service for category operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    /**
     * Create a new category
     */
    @Transactional
    public CategoryResponse createCategory(UUID storeId, CategoryRequest request) {
        log.info("Creating category for store ID: {}", storeId);

        // Check if category already exists with same slug in the store
        if (categoryRepository.existsByStoreIdAndSlug(storeId, request.slug())) {
            throw new CategoryAlreadyExistsException(storeId, request.slug());
        }

        // Validate parent category if provided
        if (request.parentId() != null) {
            Category parent = categoryRepository.findById(request.parentId())
                    .orElseThrow(() -> new CategoryNotFoundException("parentId", request.parentId()));
            
            if (!parent.getStoreId().equals(storeId)) {
                throw new CategoryException("Parent category must belong to the same store");
            }
        }

        Category category = categoryMapper.toEntity(request);
        category.setStoreId(storeId);
        category.setIsActive(true);

        Category savedCategory = categoryRepository.save(category);
        log.info("Category created successfully with ID: {}", savedCategory.getId());

        return categoryMapper.toResponse(savedCategory);
    }

    /**
     * Get category by ID
     */
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(UUID id) {
        log.info("Fetching category with ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        return categoryMapper.toResponse(category);
    }

    /**
     * Get category by store ID and slug
     */
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryByStoreAndSlug(UUID storeId, String slug) {
        log.info("Fetching category for store ID: {} and slug: {}", storeId, slug);

        Category category = categoryRepository.findByStoreIdAndSlug(storeId, slug)
                .orElseThrow(() -> new CategoryNotFoundException(storeId, slug));

        return categoryMapper.toResponse(category);
    }

    /**
     * Get all categories by store ID
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getCategoriesByStoreId(UUID storeId) {
        log.info("Fetching all categories for store ID: {}", storeId);

        List<Category> categories = categoryRepository.findByStoreId(storeId);

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    /**
     * Get all active categories by store ID (ordered by display order)
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getActiveCategoriesByStoreId(UUID storeId) {
        log.info("Fetching active categories for store ID: {}", storeId);

        List<Category> categories = categoryRepository.findByStoreIdAndIsActiveTrueOrderByDisplayOrderAsc(storeId);

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    /**
     * Get categories by store ID with pagination
     */
    @Transactional(readOnly = true)
    public PageResponse<CategoryResponse> getCategoriesByStoreIdPaginated(UUID storeId, int page, int size) {
        log.info("Fetching categories for store ID: {} - page: {}, size: {}", storeId, page, size);

        Pageable pageable = PageRequest.of(page, size, Sort.by("displayOrder").ascending());
        Page<Category> categoryPage = categoryRepository.findByStoreId(storeId, pageable);

        return PageResponse.of(
                categoryPage.getContent().stream()
                        .map(categoryMapper::toResponse)
                        .toList(),
                categoryPage.getNumber(),
                categoryPage.getSize(),
                categoryPage.getTotalElements(),
                categoryPage.getTotalPages(),
                categoryPage.isFirst(),
                categoryPage.isLast()
        );
    }

    /**
     * Get root categories (no parent) by store ID
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getRootCategoriesByStoreId(UUID storeId) {
        log.info("Fetching root categories for store ID: {}", storeId);

        List<Category> categories = categoryRepository.findByStoreIdAndParentIdIsNullOrderByDisplayOrderAsc(storeId);

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    /**
     * Get subcategories by parent ID
     */
    @Transactional(readOnly = true)
    public List<CategoryResponse> getSubcategoriesByParentId(UUID parentId) {
        log.info("Fetching subcategories for parent ID: {}", parentId);

        List<Category> categories = categoryRepository.findByParentId(parentId);

        return categories.stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    /**
     * Update category
     */
    @Transactional
    public CategoryResponse updateCategory(UUID id, CategoryUpdateRequest request) {
        log.info("Updating category with ID: {}", id);

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException(id));

        // Validate parent category if provided
        if (request.parentId() != null) {
            if (request.parentId().equals(id)) {
                throw new CategoryException("Category cannot be its own parent");
            }

            Category parent = categoryRepository.findById(request.parentId())
                    .orElseThrow(() -> new CategoryNotFoundException("parentId", request.parentId()));
            
            if (!parent.getStoreId().equals(category.getStoreId())) {
                throw new CategoryException("Parent category must belong to the same store");
            }
        }

        categoryMapper.updateEntityFromDto(request, category);
        Category updatedCategory = categoryRepository.save(category);

        log.info("Category updated successfully with ID: {}", updatedCategory.getId());
        return categoryMapper.toResponse(updatedCategory);
    }

    /**
     * Delete category
     */
    @Transactional
    public void deleteCategory(UUID id) {
        log.info("Deleting category with ID: {}", id);

        if (!categoryRepository.existsById(id)) {
            throw new CategoryNotFoundException(id);
        }

        // Check if category has subcategories
        List<Category> subcategories = categoryRepository.findByParentId(id);
        if (!subcategories.isEmpty()) {
            throw new CategoryException("Cannot delete category with subcategories. Please delete or reassign subcategories first.");
        }

        categoryRepository.deleteById(id);
        log.info("Category deleted successfully with ID: {}", id);
    }

    /**
     * Search categories by name within a store
     */
    @Transactional(readOnly = true)
    public PageResponse<CategoryResponse> searchCategories(UUID storeId, String name, int page, int size) {
        log.info("Searching categories in store {} by name: {}", storeId, name);

        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Category> categoryPage = categoryRepository.findByStoreIdAndNameContainingIgnoreCase(storeId, name, pageable);

        return PageResponse.of(
                categoryPage.getContent().stream()
                        .map(categoryMapper::toResponse)
                        .toList(),
                categoryPage.getNumber(),
                categoryPage.getSize(),
                categoryPage.getTotalElements(),
                categoryPage.getTotalPages(),
                categoryPage.isFirst(),
                categoryPage.isLast()
        );
    }

    /**
     * Get category count by store ID
     */
    @Transactional(readOnly = true)
    public long getCategoryCount(UUID storeId) {
        return categoryRepository.countByStoreId(storeId);
    }

    /**
     * Get active category count by store ID
     */
    @Transactional(readOnly = true)
    public long getActiveCategoryCount(UUID storeId) {
        return categoryRepository.countByStoreIdAndIsActiveTrue(storeId);
    }
}
