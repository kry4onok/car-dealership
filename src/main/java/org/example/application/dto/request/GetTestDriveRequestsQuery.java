package org.example.application.dto.request;

import org.example.domain.enums.TestDriveStatus;

import java.util.UUID;

public record GetTestDriveRequestsQuery(
        UUID customerId,
        TestDriveStatus status
) {
}