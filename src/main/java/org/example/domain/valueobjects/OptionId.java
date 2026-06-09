package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record OptionId(UUID value) {

    public OptionId {
        Objects.requireNonNull(value, "OptionId cannot be null");
    }

    public static OptionId generateId(){
        return new OptionId(UUID.randomUUID());
    }
}
