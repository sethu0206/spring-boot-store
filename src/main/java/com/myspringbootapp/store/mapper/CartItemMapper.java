package com.myspringbootapp.store.mapper;

import com.myspringbootapp.store.dto.CartItemDto;
import com.myspringbootapp.store.entities.CartItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")

public interface CartItemMapper {
    @Mapping(target="totalPrice",expression = "java(cartItem.getTotal())")
    public CartItemDto toCartItemDto(CartItem cartItem);
}
