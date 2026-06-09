package org.example.application.dto.request;

import org.example.domain.enums.BodyType;
import org.example.domain.enums.CarStatus;
import org.example.domain.enums.Color;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.GearBoxType;

import java.math.BigDecimal;
import java.util.UUID;

public record UpdateCarCommand(
        UUID carId,
        UUID modelId,
        BodyType bodyType,
        FuelType fuelType,
        DriveType driveType,
        GearBoxType gearboxType,
        Color color,
        int enginePowerHp,
        double engineVolumeLiters,
        BigDecimal price,
        CarStatus status
) {
}