package org.example.infrastructure.jpa.adapter;

import org.example.domain.entities.InStockOrder;
import org.example.domain.repository.InStockOrderRepository;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.InStockOrderJpaEntity;
import org.example.infrastructure.jpa.mapper.InStockOrderJpaMapper;
import org.example.infrastructure.jpa.repository.SpringDataInStockOrderJpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

@Repository
public class JpaInStockOrderRepositoryAdapter implements InStockOrderRepository {

    private final SpringDataInStockOrderJpaRepository repository;
    private final InStockOrderJpaMapper mapper;

    public JpaInStockOrderRepositoryAdapter(SpringDataInStockOrderJpaRepository repository, InStockOrderJpaMapper mapper) {
        this.repository = Objects.requireNonNull(repository, "repository cannot be null");
        this.mapper = Objects.requireNonNull(mapper, "mapper cannot be null");
    }

    @Override
    public Optional<InStockOrder> findById(OrderId id) {
        if (id == null) return Optional.empty();
        return repository.findByIdAndRemovedFalse(id.value()).map(mapper::toDomain);
    }

    @Override
    public List<InStockOrder> findAll() {
        return repository.findAllByRemovedFalse().stream().map(mapper::toDomain).toList();
    }

    @Override
    @Transactional
    public void save(InStockOrder order) {
        Objects.requireNonNull(order, "order cannot be null");

        InStockOrderJpaEntity entity = mapper.toEntity(order);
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
    public List<InStockOrder> findByCustomerId(UserId customerId) {
        if (customerId == null) return List.of();
        return repository.findAllByCustomerIdAndRemovedFalse(customerId.value()).stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<InStockOrder> findByManagerId(UserId managerId) {
        if (managerId == null) return List.of();
        return repository.findAllByManagerIdAndRemovedFalse(managerId.value()).stream()
                .map(mapper::toDomain)
                .toList();
    }
}

