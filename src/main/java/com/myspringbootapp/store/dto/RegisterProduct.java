package com.myspringbootapp.store.dto;

import lombok.Data;
import org.mapstruct.Mapping;

import java.math.BigDecimal;

@Data
public class RegisterProduct {

    private String name;
    private String description;
    private BigDecimal price;
    private Byte categoryId;

}
