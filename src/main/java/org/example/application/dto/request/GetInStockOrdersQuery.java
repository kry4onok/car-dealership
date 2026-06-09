package org.example.application.dto.request;

import org.example.domain.enums.InStockOrderStatus;

import java.util.UUID;

public record GetInStockOrdersQuery(
        UUID customerId,
        UUID managerId,
        InStockOrderStatus status
) {
}