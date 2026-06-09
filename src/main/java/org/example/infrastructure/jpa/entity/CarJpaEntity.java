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
import org.example.domain.enums.BodyType;
import org.example.domain.enums.CarStatus;
import org.example.domain.enums.Color;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.GearBoxType;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "cars")
public class CarJpaEntity extends BaseJpaEntity {

    @Column(name = "modelId", nullable = false)
    private UUID modelId;

    @Enumerated(EnumType.STRING)
    @Column(name = "bodyType", nullable = false)
    private BodyType bodyType;

    @Enumerated(EnumType.STRING)
    @Column(name = "fuelType", nullable = false)
    private FuelType fuelType;

    @Enumerated(EnumType.STRING)
    @Column(name = "driveType", nullable = false)
    private DriveType driveType;

    @Enumerated(EnumType.STRING)
    @Column(name = "gearboxType", nullable = false)
    private GearBoxType gearboxType;

    @Enumerated(EnumType.STRING)
    @Column(name = "color", nullable = false)
    private Color color;

    @Column(name = "enginePowerHp", nullable = false)
    private int enginePowerHp;

    @Column(name = "engineVolumeLiters", nullable = false, precision = 10, scale = 3)
    private BigDecimal engineVolumeLiters;

    @Column(name = "price", nullable = false, precision = 19, scale = 2)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CarStatus status;

    @Column(name = "availableForTestDrive", nullable = false)
    private boolean availableForTestDrive;
}
