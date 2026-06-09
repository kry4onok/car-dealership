package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.User;
import org.example.infrastructure.jpa.entity.UserJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface UserJpaMapper {

    @Mapping(target = "id", source = "id")
    User toDomain(UserJpaEntity entity);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    UserJpaEntity toEntity(User user);
}
