package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record CarModelId(UUID value) {

    public CarModelId {
        Objects.requireNonNull(value, "CarModelId cannot be null");
    }

    public static CarModelId generateId() { return new CarModelId(UUID.randomUUID()); }
}
