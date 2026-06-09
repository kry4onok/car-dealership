package org.example.application.dto.request;

import org.example.domain.enums.BodyType;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.NodeType;

import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.UUID;

public record UpdateCarModelCommand(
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
        EnumSet<NodeType> requiredNodes,
        EnumMap<NodeType, UUID> baseOptions
) {}