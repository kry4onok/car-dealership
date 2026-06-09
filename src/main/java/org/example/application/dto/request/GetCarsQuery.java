package org.example.application.dto.request;

import org.example.domain.enums.CarStatus;

import java.util.UUID;

public record GetCarsQuery(
        CarStatus status
) {
}