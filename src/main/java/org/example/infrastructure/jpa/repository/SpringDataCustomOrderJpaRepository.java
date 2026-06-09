package org.example.infrastructure.jpa.repository;

import org.example.infrastructure.jpa.entity.CustomOrderJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataCustomOrderJpaRepository extends JpaRepository<CustomOrderJpaEntity, UUID> {

    Optional<CustomOrderJpaEntity> findByIdAndRemovedFalse(UUID id);

    List<CustomOrderJpaEntity> findAllByRemovedFalse();

    boolean existsByIdAndRemovedFalse(UUID id);

    List<CustomOrderJpaEntity> findAllByCustomerIdAndRemovedFalse(UUID customerId);

    List<CustomOrderJpaEntity> findAllByManagerIdAndRemovedFalse(UUID managerId);
}

