package org.example.application.dto.request;

import org.example.domain.enums.BodyType;
import org.example.domain.enums.Color;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.GearBoxType;

import java.math.BigDecimal;

public record CarSearchQuery(
        BigDecimal minPrice,
        BigDecimal maxPrice,
        String brand,
        String model,
        BodyType bodyType,
        FuelType fuelType,
        Integer minEnginePowerHp,
        Integer maxEnginePowerHp,
        Double minEngineVolumeLiters,
        Double maxEngineVolumeLiters,
        GearBoxType gearboxType,
        DriveType driveType,
        Color color
) {
}