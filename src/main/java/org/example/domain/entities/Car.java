package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.enums.*;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Money;

import java.util.Objects;

public class Car {

    @Getter
    private final CarId id;

    @Getter
    private final CarModelId modelId;

    @Getter
    private final BodyType bodyType;

    @Getter
    private final FuelType fuelType;

    @Getter
    private final DriveType driveType;

    @Getter
    private final GearBoxType gearboxType;

    @Getter
    private final Color color;

    @Getter
    private final int enginePowerHp;

    @Getter
    private final double engineVolumeLiters;

    @Getter
    private final Money price;

    @Getter
    private CarStatus status;

    @Getter
    private boolean availableForTestDrive;

    public Car(
            CarId id,
            CarModelId modelId,
            BodyType bodyType,
            FuelType fuelType,
            DriveType driveType,
            GearBoxType gearboxType,
            Color color,
            int enginePowerHp,
            double engineVolumeLiters,
            Money price,
            CarStatus status,
            boolean availableForTestDrive
    ) {
        this.id = Objects.requireNonNull(id, "Car.id cannot be null");
        this.modelId = Objects.requireNonNull(modelId, "Car.modelId cannot be null");
        this.bodyType = Objects.requireNonNull(bodyType, "Car.bodyType cannot be null");
        this.fuelType = Objects.requireNonNull(fuelType, "Car.fuelType cannot be null");
        this.driveType = Objects.requireNonNull(driveType, "Car.driveType cannot be null");
        this.gearboxType = Objects.requireNonNull(gearboxType, "Car.gearboxType cannot be null");
        this.color = Objects.requireNonNull(color, "Car.color cannot be null");
        this.price = Objects.requireNonNull(price, "Car.price cannot be null");
        this.status = Objects.requireNonNull(status, "Car.status cannot be null");

        if (enginePowerHp <= 0) {
            throw new DomainValidationException("Car.enginePowerHp must be > 0");
        }
        if (engineVolumeLiters <= 0) {
            throw new DomainValidationException("Car.engineVolumeLiters must be > 0");
        }

        this.enginePowerHp = enginePowerHp;
        this.engineVolumeLiters = engineVolumeLiters;

        this.availableForTestDrive = availableForTestDrive && status == CarStatus.AVAILABLE;
    }

    public void reserve() {
        if (status != CarStatus.AVAILABLE) {
            throw new DomainValidationException("Car is not available for reservation: " + id.value());
        }
        status = CarStatus.RESERVED;
        availableForTestDrive = false;
    }

    public void markSold() {
        if (status == CarStatus.SOLD) {
            availableForTestDrive = false;
            return;
        }

        if (status != CarStatus.AVAILABLE && status != CarStatus.RESERVED) {
            throw new DomainValidationException("Car cannot be sold from status: " + status);
        }

        status = CarStatus.SOLD;
        availableForTestDrive = false;
    }

    public void enableTestDrive() {
        if (status != CarStatus.AVAILABLE) {
            throw new DomainValidationException(
                    "Only available car can be added to test drive pool: " + id.value()
            );
        }
        this.availableForTestDrive = true;
    }

    public void disableTestDrive() {
        this.availableForTestDrive = false;
    }
}
