package org.example.application.mapper;

import org.example.application.dto.response.UserResponse;
import org.example.domain.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface UserMapper {

    @Mapping(target = "userId", source = "id")
    @Mapping(target = "login", source = "login")
    UserResponse toResponse(User user);
}
