package com.myspringbootapp.store.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentResultDto {
    private String status;
    private Long orderId;
}
