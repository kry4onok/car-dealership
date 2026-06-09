package org.example.application.dto.request;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateTestDriveRequestCommand(
        UUID carId,
        LocalDateTime startsAt
) {}
