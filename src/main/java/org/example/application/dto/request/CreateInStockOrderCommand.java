package org.example.application.dto.request;

import java.util.UUID;

public record CreateInStockOrderCommand(
        UUID carId
) {}
