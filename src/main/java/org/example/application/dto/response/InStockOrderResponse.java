package org.example.application.dto.response;

import java.util.UUID;

public record InStockOrderResponse(
        UUID orderId,
        UUID carId,
        UUID customerId,
        UUID managerId,
        String status
) {
}
