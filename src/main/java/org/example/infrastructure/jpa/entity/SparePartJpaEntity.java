package org.example.infrastructure.jpa.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "spareParts")
public class SparePartJpaEntity extends BaseJpaEntity {

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "price", nullable = false, precision = 19, scale = 2)
    private BigDecimal price;

    @ElementCollection
    @CollectionTable(
            name = "sparePartCompatibleCarModels",
            joinColumns = @JoinColumn(name = "sparePartId")
    )
    @Column(name = "carModelId", nullable = false)
    private Set<UUID> compatibleCarModelIds = new HashSet<>();
}

