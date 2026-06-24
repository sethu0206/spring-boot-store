package com.codewithmosh.store.dto;

import com.codewithmosh.store.entities.OrderItem;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDto {

    private Long id;
    private BigDecimal totalPrice;
    private String status;
    private List<OrderItemDto> orderItems;
}
