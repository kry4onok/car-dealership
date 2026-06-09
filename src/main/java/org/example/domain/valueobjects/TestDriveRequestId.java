package org.example.domain.valueobjects;

import java.util.Objects;
import java.util.UUID;

public record TestDriveRequestId(UUID value) {

    public TestDriveRequestId {
        Objects.requireNonNull(value, "TestDriveRequestId cannot be null");
    }

    public static TestDriveRequestId generateId() {
        return new TestDriveRequestId(UUID.randomUUID());
    }
}