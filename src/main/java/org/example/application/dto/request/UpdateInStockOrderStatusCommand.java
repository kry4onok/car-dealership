package org.example.application.dto.request;

import org.example.domain.enums.InStockOrderStatus;

import java.util.UUID;

public record UpdateInStockOrderStatusCommand(
        UUID orderId,
        InStockOrderStatus targetStatus
) {
}