package org.example.infrastructure.jpa.repository;

import org.example.domain.enums.CarStatus;
import org.example.infrastructure.jpa.entity.CarJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataCarJpaRepository extends JpaRepository<CarJpaEntity, UUID> {

    Optional<CarJpaEntity> findByIdAndRemovedFalse(UUID id);

    List<CarJpaEntity> findAllByRemovedFalse();

    boolean existsByIdAndRemovedFalse(UUID id);

    List<CarJpaEntity> findAllByModelIdAndRemovedFalse(UUID modelId);

    List<CarJpaEntity> findAllByStatusAndRemovedFalse(CarStatus status);
}
