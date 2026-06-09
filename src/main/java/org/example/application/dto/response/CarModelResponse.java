package org.example.application.dto.response;

import org.example.domain.enums.BodyType;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.NodeType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public record CarModelResponse(
        UUID carModelId,
        BigDecimal basePrice,
        String brand,
        int modelYear,
        String equipment,
        String name,
        BodyType bodyType,
        int enginePower,
        double engineVolume,
        FuelType fuelType,
        DriveType driveType,
        Set<NodeType> requiredNodes,
        Map<NodeType, UUID> baseOptions
) {
}