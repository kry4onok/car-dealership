package org.example.application.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record TestDriveRequestResponse(
        UUID requestId,
        UUID customerId,
        UUID carId,
        LocalDateTime startsAt,
        String status
) {
}