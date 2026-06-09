package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.SparePart;
import org.example.domain.repository.SparePartRepository;
import org.example.domain.valueobjects.SparePartId;
import org.example.infrastructure.jpa.entity.SparePartJpaEntity;
import org.example.infrastructure.jpa.mapper.SparePartJpaMapper;
import org.example.infrastructure.jpa.repository.SpringDataSparePartJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaSparePartRepositoryAdapter implements SparePartRepository {

    private final SpringDataSparePartJpaRepository repository;
    private final SparePartJpaMapper mapper;

    public JpaSparePartRepositoryAdapter(SpringDataSparePartJpaRepository repository, SparePartJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<SparePart> findById(SparePartId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<SparePart> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(SparePart sparePart) {
        Objects.requireNonNull(sparePart, "sparePart cannot be null");

        SparePartJpaEntity entity = mapper.toEntity(sparePart);
        entity.setRemoved(false);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(SparePartId id) {
        if (id == null) return;

        UUID uuid = id.value();
        repository.findById(uuid).ifPresent(entity -> {
            entity.setRemoved(true);
            repository.save(entity);
        });
    }

    @Override
    public boolean existsById(SparePartId id) {
        return id != null && repository.existsByIdAndRemovedFalse(id.value());
    }
}

