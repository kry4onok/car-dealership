package org.example.infrastructure.jpa.repository;

import org.example.infrastructure.jpa.entity.TestDriveRequestJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataTestDriveRequestJpaRepository extends JpaRepository<TestDriveRequestJpaEntity, UUID> {

    Optional<TestDriveRequestJpaEntity> findByIdAndRemovedFalse(UUID id);

    List<TestDriveRequestJpaEntity> findAllByRemovedFalse();

    boolean existsByIdAndRemovedFalse(UUID id);

    List<TestDriveRequestJpaEntity> findAllByCustomerIdAndRemovedFalse(UUID customerId);
}

