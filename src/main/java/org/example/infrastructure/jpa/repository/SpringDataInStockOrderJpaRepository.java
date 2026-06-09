package org.example.infrastructure.jpa.repository;

import org.example.infrastructure.jpa.entity.InStockOrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataInStockOrderJpaRepository extends JpaRepository<InStockOrderJpaEntity, UUID> {

    Optional<InStockOrderJpaEntity> findByIdAndRemovedFalse(UUID id);

    List<InStockOrderJpaEntity> findAllByRemovedFalse();

    boolean existsByIdAndRemovedFalse(UUID id);

    List<InStockOrderJpaEntity> findAllByCustomerIdAndRemovedFalse(UUID customerId);

    List<InStockOrderJpaEntity> findAllByManagerIdAndRemovedFalse(UUID managerId);
}

