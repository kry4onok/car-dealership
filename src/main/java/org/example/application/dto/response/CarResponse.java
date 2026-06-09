package org.example.application.dto.response;

import org.example.domain.enums.BodyType;
import org.example.domain.enums.CarStatus;
import org.example.domain.enums.Color;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.GearBoxType;

import java.math.BigDecimal;
import java.util.UUID;

public record CarResponse(
        UUID carId,
        UUID modelId,
        String brand,
        String model,
        BigDecimal price,
        CarStatus status,
        BodyType bodyType,
        FuelType fuelType,
        int enginePowerHp,
        double engineVolumeLiters,
        GearBoxType gearboxType,
        DriveType driveType,
        Color color,
        boolean availableForTestDrive
) {
}