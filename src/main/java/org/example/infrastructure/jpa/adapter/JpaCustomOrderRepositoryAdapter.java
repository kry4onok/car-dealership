package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.CustomOrder;
import org.example.domain.repository.CustomOrderRepository;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.CustomOrderJpaEntity;
import org.example.infrastructure.jpa.mapper.CustomOrderJpaMapper;
import org.example.infrastructure.jpa.repository.SpringDataCustomOrderJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaCustomOrderRepositoryAdapter implements CustomOrderRepository {

    private final SpringDataCustomOrderJpaRepository repository;
    private final CustomOrderJpaMapper mapper;

    public JpaCustomOrderRepositoryAdapter(SpringDataCustomOrderJpaRepository repository, CustomOrderJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<CustomOrder> findById(OrderId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<CustomOrder> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(CustomOrder order) {
        Objects.requireNonNull(order, "order cannot be null");

        CustomOrderJpaEntity entity = mapper.toEntity(order);
        entity.setRemoved(false);
        repository.save(entity);
    }

    @Override
    @Transactional
    public void deleteById(OrderId id) {
        if (id == null) return;

        UUID uuid = id.value();
        repository.findById(uuid).ifPresent(entity -> {
            entity.setRemoved(true);
            repository.save(entity);
        });
    }

    @Override
    public boolean existsById(OrderId id) {
        return id != null && repository.existsByIdAndRemovedFalse(id.value());
    }

    @Override
    public List<CustomOrder> findByCustomerId(UserId customerId) {
        if (customerId == null) return List.of();
        return repository.findAllByCustomerIdAndRemovedFalse(customerId.value()).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<CustomOrder> findByManagerId(UserId managerId) {
        if (managerId == null) return List.of();
        return repository.findAllByManagerIdAndRemovedFalse(managerId.value()).stream()
                .map(mapper::toDomain)
                .toList();
    }
}

