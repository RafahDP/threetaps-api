package com.threetaps.api.mapper;

import org.mapstruct.Mapper;

import com.threetaps.api.dto.UserRequest;
import com.threetaps.api.dto.UserResponse;
import com.threetaps.api.entity.User;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper{
    
    User toEntity(UserRequest request);
    
    @Mapping(source = "academy.academyId", target = "academyId")
    UserResponse toResponse(User user);
}
