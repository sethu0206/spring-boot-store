package com.codewithmosh.store.dto;

import com.codewithmosh.store.entities.Product;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
public class CheckoutDto {

    private Integer cartId;

}
