package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.CarModel;
import org.example.domain.enums.NodeType;
import org.example.domain.repository.CarModelRepository;
import org.example.domain.valueobjects.CarModelId;
import org.example.infrastructure.jpa.entity.CarModelJpaEntity;
import org.example.infrastructure.jpa.mapper.CarModelJpaMapper;
import org.example.infrastructure.jpa.repository.CarModelSpecifications;
import org.example.infrastructure.jpa.repository.SpringDataCarModelJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public class JpaCarModelRepositoryAdapter implements CarModelRepository {

    private final SpringDataCarModelJpaRepository repository;
    private final CarModelJpaMapper mapper;

    public JpaCarModelRepositoryAdapter(SpringDataCarModelJpaRepository repository, CarModelJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<CarModel> findById(CarModelId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<CarModel> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(CarModel model) {
        Objects.requireNonNull(model, "model cannot be null");

        CarModelJpaEntity entity = mapper.toEntity(model);
        entity.setRemoved(false);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(CarModelId id) {
        if (id == null) return;

        UUID uuid = id.value();
        repository.findById(uuid).ifPresent(entity -> {
            entity.setRemoved(true);
            repository.save(entity);
        });
    }

    @Override
    public boolean existsById(CarModelId id) {
        return id != null && repository.existsByIdAndRemovedFalse(id.value());
    }

    @Override
    public List<CarModel> findBaseConfigurations(String brand, Set<NodeType> nodes) {
        var spec = CarModelSpecifications.notRemoved();

        var brandSpec = CarModelSpecifications.brandEquals(brand);
        if (brandSpec != null) spec = spec.and(brandSpec);

        var nodesSpec = CarModelSpecifications.hasAllNodes(nodes);
        if (nodesSpec != null) spec = spec.and(nodesSpec);

        return repository.findAll(spec).stream().map(mapper::toDomain).toList();
    }
}
