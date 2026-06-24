package com.myspringbootapp.store.mapper;

import com.myspringbootapp.store.dto.RegisterUser;
import com.myspringbootapp.store.entities.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toUser(RegisterUser UserDto);
}
