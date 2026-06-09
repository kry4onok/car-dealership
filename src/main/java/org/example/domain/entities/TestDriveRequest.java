package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.enums.TestDriveStatus;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;

import java.time.LocalDateTime;
import java.util.Objects;

public class TestDriveRequest {

    @Getter
    private final TestDriveRequestId id;

    @Getter
    private final UserId customerId;

    @Getter
    private final CarId carId;

    @Getter
    private final LocalDateTime startsAt;

    @Getter
    private TestDriveStatus status;

    public TestDriveRequest(
            TestDriveRequestId id,
            UserId customerId,
            CarId carId,
            LocalDateTime startsAt
    ) {
        this.id = Objects.requireNonNull(id, "TestDriveRequest.id cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "TestDriveRequest.customerId cannot be null");
        this.carId = Objects.requireNonNull(carId, "TestDriveRequest.carId cannot be null");
        this.startsAt = Objects.requireNonNull(startsAt, "TestDriveRequest.startsAt cannot be null");

        this.status = TestDriveStatus.CREATED;
    }

    public TestDriveRequest(
            TestDriveRequestId id,
            UserId customerId,
            CarId carId,
            LocalDateTime startsAt,
            TestDriveStatus status
    ) {
        this.id = Objects.requireNonNull(id, "TestDriveRequest.id cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "TestDriveRequest.customerId cannot be null");
        this.carId = Objects.requireNonNull(carId, "TestDriveRequest.carId cannot be null");
        this.startsAt = Objects.requireNonNull(startsAt, "TestDriveRequest.startsAt cannot be null");
        this.status = Objects.requireNonNull(status, "TestDriveRequest.status cannot be null");
    }

    public void approve() {
        require(TestDriveStatus.CREATED, "approve");
        this.status = TestDriveStatus.APPROVED;
    }

    public void cancel() {
        if (status == TestDriveStatus.CANCELLED) return;
        if (status == TestDriveStatus.APPROVED) {
            throw new DomainValidationException("Cannot cancel approved test drive request: " + id.value());
        }
        this.status = TestDriveStatus.CANCELLED;
    }

    private void require(TestDriveStatus expected, String action) {
        if (status != expected) {
            throw new DomainValidationException(
                    "Invalid status for " + action + ": expected=" + expected + ", actual=" + status
            );
        }
    }
}
