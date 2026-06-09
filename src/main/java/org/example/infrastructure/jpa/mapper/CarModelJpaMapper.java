package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.CarModel;
import org.example.domain.enums.NodeType;
import org.example.domain.valueobjects.OptionId;
import org.example.infrastructure.jpa.entity.CarModelJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface CarModelJpaMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "basePrice", source = "basePrice")
    @Mapping(target = "engineCharacteristics.enginePower", source = "enginePower")
    @Mapping(target = "engineCharacteristics.engineVolume", source = "engineVolume")
    @Mapping(target = "engineCharacteristics.fuelType", source = "fuelType")
    @Mapping(target = "requiredNodes", expression = "java(toEnumSet(entity.getRequiredNodes()))")
    @Mapping(target = "baseOptions", expression = "java(toEnumMap(entity.getBaseOptions()))")
    CarModel toDomain(CarModelJpaEntity entity);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "basePrice", source = "basePrice")
    @Mapping(target = "enginePower", source = "engineCharacteristics.enginePower")
    @Mapping(target = "engineVolume", source = "engineCharacteristics.engineVolume")
    @Mapping(target = "fuelType", source = "engineCharacteristics.fuelType")
    @Mapping(target = "requiredNodes", source = "requiredNodes")
    @Mapping(target = "baseOptions", source = "baseOptions")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    CarModelJpaEntity toEntity(CarModel model);

    default EnumSet<NodeType> toEnumSet(Set<NodeType> source) {
        return source == null ? EnumSet.noneOf(NodeType.class) : EnumSet.copyOf(source);
    }

    default EnumMap<NodeType, OptionId> toEnumMap(Map<NodeType, UUID> source) {
        EnumMap<NodeType, OptionId> out = new EnumMap<>(NodeType.class);
        if (source != null) source.forEach((k, v) -> out.put(k, new OptionId(v)));
        return out;
    }
}
