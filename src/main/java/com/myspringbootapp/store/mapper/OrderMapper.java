package com.myspringbootapp.store.mapper;

import com.myspringbootapp.store.dto.OrderDto;
import com.myspringbootapp.store.entities.Order;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDto toOrderDto(Order order);
}
