package org.example.application.dto.response;

import org.example.domain.enums.NodeType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

public record CustomOrderResponse(
        UUID orderId,
        UUID modelId,
        UUID customerId,
        UUID managerId,
        String status,
        Map<NodeType, UUID> selectedOptions,
        BigDecimal totalPrice
) {}
