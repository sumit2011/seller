package com.catalog.seller.mapper;

import com.catalog.seller.dto.SellerRequest;
import com.catalog.seller.dto.SellerResponse;
import com.catalog.seller.dto.SellerUpdateRequest;
import com.catalog.seller.entity.Seller;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper for Seller entity and DTOs
 */
@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface SellerMapper {

    /**
     * Convert SellerRequest to Seller entity
     */
    Seller toEntity(SellerRequest request);

    /**
     * Convert Seller entity to SellerResponse
     */
    SellerResponse toResponse(Seller seller);

    /**
     * Update Seller entity from SellerUpdateRequest
     */
    void updateEntityFromDto(SellerUpdateRequest request, @MappingTarget Seller seller);
}
