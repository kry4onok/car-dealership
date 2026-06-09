package org.example.application.dto.request;

import org.example.domain.enums.CustomOrderStatus;

import java.util.UUID;

public record UpdateCustomOrderStatusCommand(
        UUID orderId,
        CustomOrderStatus targetStatus
) {
}