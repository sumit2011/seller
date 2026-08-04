package com.catalog.order.mapper;

import com.catalog.order.dto.OrderItemRequest;
import com.catalog.order.dto.OrderItemResponse;
import com.catalog.order.dto.OrderRequest;
import com.catalog.order.dto.OrderResponse;
import com.catalog.order.dto.OrderUpdateRequest;
import com.catalog.order.entity.Order;
import com.catalog.order.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

/**
 * Mapper for Order and OrderItem entities and DTOs
 */
@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface OrderMapper {

    /**
     * Convert OrderRequest to Order entity
     */
    Order toEntity(OrderRequest request);

    /**
     * Convert Order entity to OrderResponse
     */
    OrderResponse toResponse(Order order);

    /**
     * Update Order entity from OrderUpdateRequest
     */
    void updateEntityFromDto(OrderUpdateRequest request, @MappingTarget Order order);

    /**
     * Convert OrderItemRequest to OrderItem entity
     */
    OrderItem toItemEntity(OrderItemRequest request);

    /**
     * Convert OrderItem entity to OrderItemResponse
     */
    OrderItemResponse toItemResponse(OrderItem orderItem);

    /**
     * Convert list of OrderItem to OrderItemResponse
     */
    List<OrderItemResponse> toItemResponseList(List<OrderItem> orderItems);
}
