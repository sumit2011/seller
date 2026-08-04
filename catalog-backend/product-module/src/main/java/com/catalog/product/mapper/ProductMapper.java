package com.catalog.product.mapper;

import com.catalog.product.dto.ProductRequest;
import com.catalog.product.dto.ProductResponse;
import com.catalog.product.dto.ProductUpdateRequest;
import com.catalog.product.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper for Product entity and DTOs
 */
@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface ProductMapper {

    /**
     * Convert ProductRequest to Product entity
     */
    Product toEntity(ProductRequest request);

    /**
     * Convert Product entity to ProductResponse
     */
    ProductResponse toResponse(Product product);

    /**
     * Update Product entity from ProductUpdateRequest
     */
    void updateEntityFromDto(ProductUpdateRequest request, @MappingTarget Product product);
}
