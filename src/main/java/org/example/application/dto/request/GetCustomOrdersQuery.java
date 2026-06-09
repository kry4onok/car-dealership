package org.example.application.dto.request;

import org.example.domain.enums.CustomOrderStatus;

import java.util.UUID;

public record GetCustomOrdersQuery(
        UUID customerId,
        UUID managerId,
        CustomOrderStatus status
) {
}