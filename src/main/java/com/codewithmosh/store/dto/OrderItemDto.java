package com.codewithmosh.store.dto;

import com.codewithmosh.store.entities.Product;
import jakarta.persistence.Column;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemDto {
    private int quantity;
    private OrderProductDto product;
    private BigDecimal totalPrice;
}
