package org.example.application.dto.request;

import org.example.domain.enums.NodeType;

import java.util.Map;
import java.util.UUID;

public record CreateCustomOrderCommand(
        UUID modelId,
        Map<NodeType, UUID> selectedOptions
) {}
