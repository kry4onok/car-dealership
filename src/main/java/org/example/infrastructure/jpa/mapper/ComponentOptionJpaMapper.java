package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.ComponentOption;
import org.example.domain.valueobjects.CarModelId;
import org.example.infrastructure.jpa.entity.ComponentOptionJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface ComponentOptionJpaMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "deltaPrice", source = "deltaPrice")
    @Mapping(target = "compatibleCarModels", expression = "java(toCarModelIdSet(entity.getCompatibleCarModelIds()))")
    ComponentOption toDomain(ComponentOptionJpaEntity entity);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "deltaPrice", source = "deltaPrice")
    @Mapping(target = "compatibleCarModelIds", expression = "java(toUuidSet(option.getCompatibleCarModels()))")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    ComponentOptionJpaEntity toEntity(ComponentOption option);

    default Set<CarModelId> toCarModelIdSet(Set<UUID> source) {
        if (source == null) return Set.of();
        return source.stream().map(CarModelId::new).collect(Collectors.toSet());
    }

    default Set<UUID> toUuidSet(Set<CarModelId> source) {
        if (source == null) return Set.of();
        return source.stream().map(CarModelId::value).collect(Collectors.toSet());
    }
}
