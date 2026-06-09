package org.example.infrastructure.jpa.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.MapKeyEnumerated;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.domain.enums.CustomOrderStatus;
import org.example.domain.enums.NodeType;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "customOrders")
public class CustomOrderJpaEntity extends BaseJpaEntity {

    @Column(name = "customerId", nullable = false)
    private UUID customerId;

    @Column(name = "managerId", nullable = false)
    private UUID managerId;

    @Column(name = "carModelId", nullable = false)
    private UUID carModelId;

    @Column(name = "totalPrice", nullable = false, precision = 19, scale = 2)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private CustomOrderStatus status;

    @ElementCollection
    @CollectionTable(
            name = "customOrderSelectedOptions",
            joinColumns = @JoinColumn(name = "orderId")
    )
    @MapKeyEnumerated(EnumType.STRING)
    @MapKeyColumn(name = "nodeType")
    @Column(name = "optionId", nullable = false)
    private Map<NodeType, UUID> selectedOptions;
}

