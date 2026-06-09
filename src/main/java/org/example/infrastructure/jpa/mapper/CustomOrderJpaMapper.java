package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.CustomOrder;
import org.example.domain.enums.NodeType;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Configuration;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OptionId;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.CustomOrderJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface CustomOrderJpaMapper {

    default CustomOrder toDomain(CustomOrderJpaEntity entity) {
        if (entity == null) return null;

        Configuration configuration = toConfiguration(entity.getCarModelId(), entity.getSelectedOptions());
        return new CustomOrder(
                new OrderId(entity.getId()),
                new UserId(entity.getCustomerId()),
                new UserId(entity.getManagerId()),
                configuration,
                new Money(entity.getTotalPrice()),
                entity.getStatus()
        );
    }

    @Mapping(target = "id", source = "id")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "managerId", source = "managerId")
    @Mapping(target = "totalPrice", source = "totalPrice")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "carModelId", expression = "java(order.getConfiguration().modelId().value())")
    @Mapping(target = "selectedOptions", expression = "java(toUuidMap(order.getConfiguration()))")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    CustomOrderJpaEntity toEntity(CustomOrder order);

    default Configuration toConfiguration(UUID modelId, Map<NodeType, UUID> selected) {
        EnumMap<NodeType, OptionId> out = new EnumMap<>(NodeType.class);
        if (selected != null) selected.forEach((k, v) -> out.put(k, new OptionId(v)));
        return new Configuration(new CarModelId(modelId), out);
    }

    default Map<NodeType, UUID> toUuidMap(Configuration configuration) {
        Map<NodeType, OptionId> selected = configuration.asMap();
        EnumMap<NodeType, UUID> out = new EnumMap<>(NodeType.class);
        selected.forEach((k, v) -> out.put(k, v.value()));
        return out;
    }
}
