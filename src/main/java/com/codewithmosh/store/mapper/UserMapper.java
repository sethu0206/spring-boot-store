package com.codewithmosh.store.mapper;

import com.codewithmosh.store.dto.RegisterUser;
import com.codewithmosh.store.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(RegisterUser UserDto);
}
