package org.example.infrastructure.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.domain.enums.TestDriveStatus;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "testDriveRequests")
public class TestDriveRequestJpaEntity extends BaseJpaEntity {

    @Column(name = "customerId", nullable = false)
    private UUID customerId;

    @Column(name = "carId", nullable = false)
    private UUID carId;

    @Column(name = "startsAt", nullable = false)
    private LocalDateTime startsAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TestDriveStatus status;
}

