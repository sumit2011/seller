package com.catalog.category.mapper;

import com.catalog.category.dto.CategoryRequest;
import com.catalog.category.dto.CategoryResponse;
import com.catalog.category.dto.CategoryUpdateRequest;
import com.catalog.category.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper for Category entity and DTOs
 */
@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface CategoryMapper {

    /**
     * Convert CategoryRequest to Category entity
     */
    Category toEntity(CategoryRequest request);

    /**
     * Convert Category entity to CategoryResponse
     */
    CategoryResponse toResponse(Category category);

    /**
     * Update Category entity from CategoryUpdateRequest
     */
    void updateEntityFromDto(CategoryUpdateRequest request, @MappingTarget Category category);
}
