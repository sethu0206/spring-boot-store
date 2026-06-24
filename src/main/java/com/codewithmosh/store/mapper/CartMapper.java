package com.codewithmosh.store.mapper;

import com.codewithmosh.store.dto.CartDto;
import com.codewithmosh.store.entities.Cart;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartMapper {
    public CartDto toCartDto(Cart cart);
}
