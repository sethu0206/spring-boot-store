package com.myspringbootapp.store.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CheckOutResponseDto {
    private Long orderId;
    private String url;
}
