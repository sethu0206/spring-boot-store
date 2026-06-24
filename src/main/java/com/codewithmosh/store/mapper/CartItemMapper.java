package com.codewithmosh.store.mapper;

import com.codewithmosh.store.dto.CartItemDto;
import com.codewithmosh.store.entities.CartItem;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")

public interface CartItemMapper {
    @Mapping(target="totalPrice",expression = "java(cartItem.getTotal())")
    public CartItemDto toCartItemDto(CartItem cartItem);
}
