package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.SparePart;
import org.example.infrastructure.jpa.entity.SparePartJpaEntity;
import org.example.domain.valueobjects.CarModelId;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface SparePartJpaMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "compatibleModels", expression = "java(toCarModelIdSet(entity.getCompatibleCarModelIds()))")
    SparePart toDomain(SparePartJpaEntity entity);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "compatibleCarModelIds", expression = "java(toUuidSet(sparePart.getCompatibleModels()))")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    SparePartJpaEntity toEntity(SparePart sparePart);

    default Set<CarModelId> toCarModelIdSet(Set<java.util.UUID> source) {
        if (source == null) return java.util.Set.of();
        return source.stream().map(CarModelId::new).collect(Collectors.toSet());
    }

    default Set<UUID> toUuidSet(Set<CarModelId> source) {
        if (source == null) return Set.of();
        return source.stream().map(CarModelId::value).collect(Collectors.toSet());
    }
}
