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
import org.example.domain.enums.InStockOrderStatus;

import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "inStockOrders")
public class InStockOrderJpaEntity extends BaseJpaEntity {

    @Column(name = "customerId", nullable = false)
    private UUID customerId;

    @Column(name = "managerId", nullable = false)
    private UUID managerId;

    @Column(name = "carId", nullable = false)
    private UUID carId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private InStockOrderStatus status;
}

