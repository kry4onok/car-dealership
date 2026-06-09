package org.example.infrastructure.jpa.repository;

import org.example.infrastructure.jpa.entity.SparePartJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataSparePartJpaRepository extends JpaRepository<SparePartJpaEntity, UUID> {

    Optional<SparePartJpaEntity> findByIdAndRemovedFalse(UUID id);

    List<SparePartJpaEntity> findAllByRemovedFalse();

    boolean existsByIdAndRemovedFalse(UUID id);
}

