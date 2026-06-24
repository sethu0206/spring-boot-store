package com.myspringbootapp.store.mapper;

import com.myspringbootapp.store.dto.CartDto;
import com.myspringbootapp.store.entities.Cart;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CartMapper {
    public CartDto toCartDto(Cart cart);
}
