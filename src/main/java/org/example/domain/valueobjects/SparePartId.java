package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record SparePartId(UUID value) {

    public SparePartId {
        Objects.requireNonNull(value, "SparePartId cannot be null");
    }

    public static SparePartId generateId() {
        return new SparePartId(UUID.randomUUID());
    }
}