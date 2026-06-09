package org.example.infrastructure.inmemory;

import org.example.domain.entities.CustomOrder;
import org.example.domain.repository.CustomOrderRepository;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("inmemory")
public class InMemoryCustomOrderRepository implements CustomOrderRepository {

    private final Map<OrderId, CustomOrder> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<CustomOrder> findById(OrderId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<CustomOrder> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public void save(CustomOrder order) {
        storage.put(order.getId(), order);
    }

    @Override
    public void deleteById(OrderId id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(OrderId id) {
        return storage.containsKey(id);
    }

    @Override
    public List<CustomOrder> findByCustomerId(UserId customerId) {
        return storage.values().stream()
                .filter(order -> order.getCustomerId().equals(customerId))
                .toList();
    }

    @Override
    public List<CustomOrder> findByManagerId(UserId managerId) {
        return storage.values().stream()
                .filter(order -> order.getManagerId().equals(managerId))
                .toList();
    }
}
