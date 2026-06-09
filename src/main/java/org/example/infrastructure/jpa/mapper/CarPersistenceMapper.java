package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.Car;
import org.example.infrastructure.jpa.entity.CarJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface CarPersistenceMapper {

    @Mapping(target = "id", source = "id")
    @Mapping(target = "modelId", source = "modelId")
    @Mapping(target = "bodyType", source = "bodyType")
    @Mapping(target = "fuelType", source = "fuelType")
    @Mapping(target = "driveType", source = "driveType")
    @Mapping(target = "gearboxType", source = "gearboxType")
    @Mapping(target = "color", source = "color")
    @Mapping(target = "enginePowerHp", source = "enginePowerHp")
    @Mapping(target = "engineVolumeLiters", source = "engineVolumeLiters")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "availableForTestDrive", source = "availableForTestDrive")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    CarJpaEntity toJpa(Car car);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "modelId", source = "modelId")
    @Mapping(target = "bodyType", source = "bodyType")
    @Mapping(target = "fuelType", source = "fuelType")
    @Mapping(target = "driveType", source = "driveType")
    @Mapping(target = "gearboxType", source = "gearboxType")
    @Mapping(target = "color", source = "color")
    @Mapping(target = "enginePowerHp", source = "enginePowerHp")
    @Mapping(target = "engineVolumeLiters", source = "engineVolumeLiters")
    @Mapping(target = "price", source = "price")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "availableForTestDrive", source = "availableForTestDrive")
    Car toDomain(CarJpaEntity entity);
}
