package org.example.application.mapper;

import org.example.application.dto.request.CreateCustomOrderCommand;
import org.example.application.dto.response.CustomOrderResponse;
import org.example.domain.entities.CustomOrder;
import org.example.domain.enums.NodeType;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Configuration;
import org.example.domain.valueobjects.OptionId;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface CustomOrderMapper {

    default Configuration toConfiguration(CreateCustomOrderCommand command) {
        EnumMap<NodeType, OptionId> selectedOptions = new EnumMap<>(NodeType.class);

        for (Map.Entry<NodeType, UUID> entry : command.selectedOptions().entrySet()) {
            selectedOptions.put(entry.getKey(), new OptionId(entry.getValue()));
        }

        return new Configuration(
                new CarModelId(command.modelId()),
                selectedOptions
        );
    }

    @Mapping(target = "orderId", source = "id")
    @Mapping(target = "modelId", expression = "java(order.getConfiguration().modelId().value())")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "managerId", source = "managerId")
    @Mapping(target = "status", expression = "java(order.getStatus().name())")
    @Mapping(target = "selectedOptions", expression = "java(toUuidMap(order.getConfiguration().asMap()))")
    @Mapping(target = "totalPrice", source = "totalPrice")
    CustomOrderResponse toResponse(CustomOrder order);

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
