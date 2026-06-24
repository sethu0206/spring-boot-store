package com.codewithmosh.store.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemDto {
    private int id;
    private int  quantity;
    private BigDecimal totalPrice;
}
