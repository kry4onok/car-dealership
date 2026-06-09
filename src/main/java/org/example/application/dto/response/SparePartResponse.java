package org.example.application.dto.response;

import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record SparePartResponse(
        UUID sparePartId,
        String name,
        BigDecimal price,
        Set<UUID> compatibleModels
) {
}