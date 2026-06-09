package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record OrderId(UUID value) {
    public OrderId {
        Objects.requireNonNull(value, "OrderId cannot be null");
    }

    public static OrderId generateId() {
        return new OrderId(UUID.randomUUID());
    }
}