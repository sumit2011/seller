package com.catalog.catalog.mapper;

import com.catalog.catalog.dto.StoreRequest;
import com.catalog.catalog.dto.StoreResponse;
import com.catalog.catalog.dto.StoreUpdateRequest;
import com.catalog.catalog.entity.Store;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper for Store entity and DTOs
 */
@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface StoreMapper {

    /**
     * Convert StoreRequest to Store entity
     */
    Store toEntity(StoreRequest request);

    /**
     * Convert Store entity to StoreResponse
     */
    StoreResponse toResponse(Store store);

    /**
     * Update Store entity from StoreUpdateRequest
     */
    void updateEntityFromDto(StoreUpdateRequest request, @MappingTarget Store store);
}
