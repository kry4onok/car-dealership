package org.example.application.mapper;

import org.example.application.dto.request.CreateCarModelCommand;
import org.example.application.dto.request.UpdateCarModelCommand;
import org.example.application.dto.response.CarModelResponse;
import org.example.domain.entities.CarModel;
import org.example.domain.enums.NodeType;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.EngineCharacteristics;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OptionId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface CarModelMapper {

    default CarModel toNewCarModel(CarModelId carModelId, CreateCarModelCommand command) {
        return new CarModel(
                carModelId,
                new Money(command.basePrice()),
                command.brand(),
                command.modelYear(),
                command.equipment(),
                command.name(),
                command.bodyType(),
                new EngineCharacteristics(
                        command.enginePower(),
                        command.engineVolume(),
                        command.fuelType()
                ),
                command.driveType(),
                command.requiredNodes(),
                toOptionIdMap(command.baseOptions())
        );
    }

    default CarModel toUpdatedCarModel(CarModelId carModelId, UpdateCarModelCommand command) {
        return new CarModel(
                carModelId,
                new Money(command.basePrice()),
                command.brand(),
                command.modelYear(),
                command.equipment(),
                command.name(),
                command.bodyType(),
                new EngineCharacteristics(
                        command.enginePower(),
                        command.engineVolume(),
                        command.fuelType()
                ),
                command.driveType(),
                command.requiredNodes(),
                toOptionIdMap(command.baseOptions())
        );
    }

    @Mapping(target = "carModelId", source = "id")
    @Mapping(target = "basePrice", source = "basePrice")
    @Mapping(target = "enginePower", source = "engineCharacteristics.enginePower")
    @Mapping(target = "engineVolume", source = "engineCharacteristics.engineVolume")
    @Mapping(target = "fuelType", source = "engineCharacteristics.fuelType")
    @Mapping(target = "requiredNodes", source = "requiredNodes")
    @Mapping(target = "baseOptions", expression = "java(toUuidMap(carModel.getBaseOptions()))")
    CarModelResponse toResponse(CarModel carModel);

    default EnumMap<NodeType, OptionId> toOptionIdMap(Map<NodeType, UUID> source) {
        EnumMap<NodeType, OptionId> result = new EnumMap<>(NodeType.class);
        for (Map.Entry<NodeType, UUID> entry : source.entrySet()) {
            result.put(entry.getKey(), new OptionId(entry.getValue()));
        }
        return result;
    }

    default Map<NodeType, UUID> toUuidMap(Map<NodeType, OptionId> source) {
        return source.entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().value(),
                        (a, b) -> b,
                        () -> new EnumMap<>(NodeType.class)
                ));
    }
}
