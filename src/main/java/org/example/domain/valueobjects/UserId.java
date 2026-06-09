package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record UserId(UUID value) {

    public UserId{
        Objects.requireNonNull(value, "UserId cannot be null");
    }

    public static UserId generateId(){
        return new UserId(UUID.randomUUID());
    }
}
