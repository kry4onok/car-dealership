package org.example.infrastructure.jpa.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.MapKeyEnumerated;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;
import org.example.domain.enums.BodyType;
import org.example.domain.enums.DriveType;
import org.example.domain.enums.FuelType;
import org.example.domain.enums.NodeType;

import java.math.BigDecimal;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "carModels")
public class CarModelJpaEntity extends BaseJpaEntity {

    @Column(name = "basePrice", nullable = false, precision = 19, scale = 2)
    private BigDecimal basePrice;

    @Column(name = "brand", nullable = false)
    private String brand;

    @Column(name = "modelYear", nullable = false)
    private int modelYear;

    @Column(name = "equipment", nullable = false)
    private String equipment;

    @Column(name = "name", nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "bodyType", nullable = false)
    private BodyType bodyType;

    @Column(name = "enginePower", nullable = false)
    private int enginePower;

    @Column(name = "engineVolume", nullable = false, precision = 10, scale = 3)
    private BigDecimal engineVolume;

    @Enumerated(EnumType.STRING)
    @Column(name = "fuelType", nullable = false)
    private FuelType fuelType;

    @Enumerated(EnumType.STRING)
    @Column(name = "driveType", nullable = false)
    private DriveType driveType;

    @ElementCollection(targetClass = NodeType.class)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "carModelRequiredNodes",
            joinColumns = @JoinColumn(name = "carModelId")
    )
    @Column(name = "nodeType", nullable = false)
    private Set<NodeType> requiredNodes = EnumSet.noneOf(NodeType.class);

    @ElementCollection
    @CollectionTable(
            name = "carModelBaseOptions",
            joinColumns = @JoinColumn(name = "carModelId")
    )
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "nodeType")
    @Column(name = "optionId", nullable = false)
    private Map<NodeType, UUID> baseOptions;
}

