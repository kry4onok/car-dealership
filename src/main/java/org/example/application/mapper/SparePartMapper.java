package org.example.application.mapper;

import org.example.application.dto.request.CreateSparePartCommand;
import org.example.application.dto.request.UpdateSparePartCommand;
import org.example.application.dto.response.SparePartResponse;
import org.example.domain.entities.SparePart;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.SparePartId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface SparePartMapper {

    default SparePart toNewSparePart(SparePartId sparePartId, CreateSparePartCommand command) {
        return new SparePart(
                sparePartId,
                command.name(),
                new Money(command.price()),
                command.compatibleModels()
                        .stream()
                        .map(CarModelId::new)
                        .collect(Collectors.toSet())
        );
    }

    default SparePart toUpdatedSparePart(SparePartId sparePartId, UpdateSparePartCommand command) {
        return new SparePart(
                sparePartId,
                command.name(),
                new Money(command.price()),
                command.compatibleModels()
                        .stream()
                        .map(CarModelId::new)
                        .collect(Collectors.toSet())
        );
    }

    @Mapping(target = "sparePartId", source = "id")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "compatibleModels", expression = "java(toUuidSet(sparePart.compatibleModels()))")
    SparePartResponse toResponse(SparePart sparePart);

    default Set<UUID> toUuidSet(Set<CarModelId> source) {
        if (source == null) return Set.of();
        return source.stream().map(CarModelId::value).collect(Collectors.toSet());
    }
}
