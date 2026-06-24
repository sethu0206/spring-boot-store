package com.codewithmosh.store.dto;


import lombok.Data;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class CartDto {

    private int id;

    private Date createdDate;

    private List<CartItemDto> items;

    private BigDecimal totalPrice;
    public void addItem(CartItemDto item) {
        items.add(item);
    }

    public void totalCartPrice() {
        BigDecimal totalPrice = BigDecimal.ZERO;
        for (CartItemDto item : items) {
            totalPrice = totalPrice.add(item.getTotalPrice());
        }
        this.totalPrice = totalPrice;
    }
}
