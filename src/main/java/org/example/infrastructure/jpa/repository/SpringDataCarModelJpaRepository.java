package org.example.infrastructure.jpa.repository;

import org.example.infrastructure.jpa.entity.CarModelJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataCarModelJpaRepository extends JpaRepository<CarModelJpaEntity, UUID>, JpaSpecificationExecutor<CarModelJpaEntity> {

    Optional<CarModelJpaEntity> findByIdAndRemovedFalse(UUID id);

    List<CarModelJpaEntity> findAllByRemovedFalse();

    boolean existsByIdAndRemovedFalse(UUID id);
}
