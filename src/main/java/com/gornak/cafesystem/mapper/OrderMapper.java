package com.gornak.cafesystem.mapper;

import com.gornak.cafesystem.dto.response.OrderItemResponse;
import com.gornak.cafesystem.dto.response.OrderResponse;
import com.gornak.cafesystem.entity.Order;
import com.gornak.cafesystem.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.math.BigDecimal;
import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    @Mapping(target = "createdByEmail", source = "createdBy.email")
    @Mapping(target = "items", source = "orderItems")
    @Mapping(target = "totalPrice", expression = "java(calculateTotal(order))")
    OrderResponse toResponse(Order order);

    List<OrderResponse> toResponseList(List<Order> orders);

    @Mapping(target = "menuItemId", source = "menuItem.id")
    @Mapping(target = "menuItemName", source = "menuItem.name")
    @Mapping(target = "subtotal", expression = "java(item.getPrice().multiply(java.math.BigDecimal.valueOf(item.getQuantity())))")
    OrderItemResponse toItemResponse(OrderItem item);

    default BigDecimal calculateTotal(Order order) {
        if (order.getOrderItems() == null) return BigDecimal.ZERO;
        return order.getOrderItems().stream()
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
