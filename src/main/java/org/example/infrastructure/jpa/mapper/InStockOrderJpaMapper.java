package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.InStockOrder;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.InStockOrderJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface InStockOrderJpaMapper {

    default InStockOrder toDomain(InStockOrderJpaEntity entity) {
        if (entity == null) return null;
        return new InStockOrder(
                new OrderId(entity.getId()),
                new UserId(entity.getCustomerId()),
                new UserId(entity.getManagerId()),
                new CarId(entity.getCarId()),
                entity.getStatus()
        );
    }

    @Mapping(target = "id", source = "id")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "managerId", source = "managerId")
    @Mapping(target = "carId", source = "carId")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    InStockOrderJpaEntity toEntity(InStockOrder order);
}
