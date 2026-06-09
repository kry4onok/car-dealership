package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.Car;
import org.example.domain.enums.CarStatus;
import org.example.domain.repository.CarRepository;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.example.infrastructure.jpa.entity.CarJpaEntity;
import org.example.infrastructure.jpa.mapper.CarPersistenceMapper;
import org.example.infrastructure.jpa.repository.SpringDataCarJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaCarRepositoryAdapter implements CarRepository {

    private final SpringDataCarJpaRepository repository;
    private final CarPersistenceMapper mapper;

    public JpaCarRepositoryAdapter(
            SpringDataCarJpaRepository repository,
            CarPersistenceMapper mapper
    ) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<Car> findById(CarId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<Car> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(Car car) {
        Objects.requireNonNull(car, "car cannot be null");

        CarJpaEntity entity = mapper.toJpa(car);
        entity.setRemoved(false);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(CarId id) {
        if (id == null) return;

        UUID uuid = id.value();
        repository.findById(uuid).ifPresent(entity -> {
            entity.setRemoved(true);
            repository.save(entity);
        });
    }

    @Override
    public boolean existsById(CarId id) {
        return id != null && repository.existsByIdAndRemovedFalse(id.value());
    }

    @Override
    public List<Car> findByModelId(CarModelId modelId) {
        if (modelId == null) return List.of();

        return repository.findAllByModelIdAndRemovedFalse(modelId.value()).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<Car> findByStatus(CarStatus status) {
        if (status == null) return List.of();

        return repository.findAllByStatusAndRemovedFalse(status).stream()
                .map(mapper::toDomain)
                .toList();
    }
}
