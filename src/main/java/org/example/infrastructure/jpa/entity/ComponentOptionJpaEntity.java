package org.example.infrastructure.jpa.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.domain.enums.NodeType;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "componentOptions")
public class ComponentOptionJpaEntity extends BaseJpaEntity {

    @Enumerated(EnumType.STRING)
    @Column(name = "nodeType", nullable = false)
    private NodeType nodeType;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "deltaPrice", nullable = false, precision = 19, scale = 2)
    private BigDecimal deltaPrice;

    @ElementCollection
    @CollectionTable(
            name = "componentOptionCompatibleCarModels",
            joinColumns = @JoinColumn(name = "optionId")
    )
    @Column(name = "carModelId", nullable = false)
    private Set<UUID> compatibleCarModelIds = new HashSet<>();
}

