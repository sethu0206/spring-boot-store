package com.codewithmosh.store.mapper;

import com.codewithmosh.store.dto.OrderDto;
import com.codewithmosh.store.entities.Order;
import org.mapstruct.Mapper;
@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderDto toOrderDto(Order order);
}
