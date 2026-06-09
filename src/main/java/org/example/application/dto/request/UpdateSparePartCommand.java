package org.example.application.dto.request;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record UpdateSparePartCommand(
        UUID sparePartId,
        String name,
        BigDecimal price,
        Set<UUID> compatibleModels
) {
}