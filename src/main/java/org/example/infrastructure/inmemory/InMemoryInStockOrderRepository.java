package org.example.infrastructure.inmemory;

import org.example.domain.entities.InStockOrder;
import org.example.domain.repository.InStockOrderRepository;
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
public class InMemoryInStockOrderRepository implements InStockOrderRepository {

    private final Map<OrderId, InStockOrder> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<InStockOrder> findById(OrderId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<InStockOrder> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public void save(InStockOrder order) {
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
    public List<InStockOrder> findByCustomerId(UserId customerId) {
        return storage.values().stream()
                .filter(order -> order.getCustomerId().equals(customerId))
                .toList();
    }

    @Override
    public List<InStockOrder> findByManagerId(UserId managerId) {
        return storage.values().stream()
                .filter(order -> order.getManagerId().equals(managerId))
                .toList();
    }
}
