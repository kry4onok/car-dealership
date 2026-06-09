package org.example.application.mapper;

import org.example.application.dto.request.CreateCarCommand;
import org.example.application.dto.request.UpdateCarCommand;
import org.example.application.dto.response.CarListItemResponse;
import org.example.application.dto.response.CarResponse;
import org.example.domain.entities.Car;
import org.example.domain.entities.CarModel;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface CarMapper {

    default Car toNewCar(CarId carId, CreateCarCommand command) {
        return new Car(
                carId,
                new CarModelId(command.modelId()),
                command.bodyType(),
                command.fuelType(),
                command.driveType(),
                command.gearboxType(),
                command.color(),
                command.enginePowerHp(),
                command.engineVolumeLiters(),
                new Money(command.price()),
                command.status(),
                false
        );
    }

    default Car toUpdatedCar(CarId carId, UpdateCarCommand command, boolean availableForTestDrive) {
        return new Car(
                carId,
                new CarModelId(command.modelId()),
                command.bodyType(),
                command.fuelType(),
                command.driveType(),
                command.gearboxType(),
                command.color(),
                command.enginePowerHp(),
                command.engineVolumeLiters(),
                new Money(command.price()),
                command.status(),
                availableForTestDrive
        );
    }

    @Mapping(target = "carId", source = "car.id")
    @Mapping(target = "modelId", source = "car.modelId")
    @Mapping(target = "brand", source = "model.brand")
    @Mapping(target = "model", source = "model.name")
    @Mapping(target = "price", source = "car.price")
    @Mapping(target = "status", source = "car.status")
    @Mapping(target = "bodyType", source = "car.bodyType")
    @Mapping(target = "fuelType", source = "car.fuelType")
    @Mapping(target = "enginePowerHp", source = "car.enginePowerHp")
    @Mapping(target = "engineVolumeLiters", source = "car.engineVolumeLiters")
    @Mapping(target = "gearboxType", source = "car.gearboxType")
    @Mapping(target = "driveType", source = "car.driveType")
    @Mapping(target = "color", source = "car.color")
    @Mapping(target = "availableForTestDrive", source = "car.availableForTestDrive")
    CarResponse toResponse(Car car, CarModel model);

    @Mapping(target = "carId", source = "car.id")
    @Mapping(target = "brand", source = "model.brand")
    @Mapping(target = "model", source = "model.name")
    @Mapping(target = "price", source = "car.price")
    @Mapping(target = "bodyType", source = "car.bodyType")
    @Mapping(target = "fuelType", source = "car.fuelType")
    @Mapping(target = "enginePowerHp", source = "car.enginePowerHp")
    @Mapping(target = "engineVolumeLiters", source = "car.engineVolumeLiters")
    @Mapping(target = "gearboxType", source = "car.gearboxType")
    @Mapping(target = "driveType", source = "car.driveType")
    @Mapping(target = "color", source = "car.color")
    CarListItemResponse toListItemResponse(Car car, CarModel model);
}
