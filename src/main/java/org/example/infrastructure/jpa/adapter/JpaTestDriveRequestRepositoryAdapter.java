package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.TestDriveRequest;
import org.example.domain.repository.TestDriveRequestRepository;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.TestDriveRequestJpaEntity;
import org.example.infrastructure.jpa.mapper.TestDriveRequestJpaMapper;
import org.example.infrastructure.jpa.repository.SpringDataTestDriveRequestJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaTestDriveRequestRepositoryAdapter implements TestDriveRequestRepository {

    private final SpringDataTestDriveRequestJpaRepository repository;
    private final TestDriveRequestJpaMapper mapper;

    public JpaTestDriveRequestRepositoryAdapter(SpringDataTestDriveRequestJpaRepository repository, TestDriveRequestJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<TestDriveRequest> findById(TestDriveRequestId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<TestDriveRequest> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(TestDriveRequest request) {
        Objects.requireNonNull(request, "request cannot be null");

        TestDriveRequestJpaEntity entity = mapper.toEntity(request);
        entity.setRemoved(false);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(TestDriveRequestId id) {
        if (id == null) return;

        UUID uuid = id.value();
        repository.findById(uuid).ifPresent(entity -> {
            entity.setRemoved(true);
            repository.save(entity);
        });
    }

    @Override
    public boolean existsById(TestDriveRequestId id) {
        return id != null && repository.existsByIdAndRemovedFalse(id.value());
    }

    @Override
    public List<TestDriveRequest> findByCustomerId(UserId customerId) {
        if (customerId == null) return List.of();
        return repository.findAllByCustomerIdAndRemovedFalse(customerId.value()).stream()
                .map(mapper::toDomain)
                .toList();
    }
}

