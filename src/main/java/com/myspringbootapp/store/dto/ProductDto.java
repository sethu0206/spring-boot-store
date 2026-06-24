package com.myspringbootapp.store.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProductDto {
private Long id;
private String name;
private String description;
private BigDecimal price;
private Byte categoryId;

}
