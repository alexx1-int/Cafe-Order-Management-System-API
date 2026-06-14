package com.gornak.cafesystem.dto.response;

import com.gornak.cafesystem.enums.OrderStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private Integer tableNumber;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdByEmail;
    private List<OrderItemResponse> items;
    private BigDecimal totalPrice;
}
