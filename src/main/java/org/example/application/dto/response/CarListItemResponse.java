package org.example.application.dto.response;

import org.example.domain.enums.*;

import java.math.BigDecimal;
import java.util.UUID;

public record CarListItemResponse(
        UUID carId,
        String brand,
        String model,
        BigDecimal price,
        BodyType bodyType,
        FuelType fuelType,
        int enginePowerHp,
        double engineVolumeLiters,
        GearBoxType gearboxType,
        DriveType driveType,
        Color color
) {
}