package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record CarId(UUID value) {

    public CarId {
        Objects.requireNonNull(value, "CarId cannot be null");
    }

    public static CarId generateId() { return new CarId(UUID.randomUUID()); }
}
