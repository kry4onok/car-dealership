package org.example.infrastructure.inmemory;

import org.example.domain.entities.SparePart;
import org.example.domain.repository.SparePartRepository;
import org.example.domain.valueobjects.SparePartId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("inmemory")
public class InMemorySparePartRepository implements SparePartRepository {

    private final Map<SparePartId, SparePart> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<SparePart> findById(SparePartId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<SparePart> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public void save(SparePart sparePart) {
        storage.put(sparePart.getId(), sparePart);
    }

    @Override
    public void deleteById(SparePartId id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(SparePartId id) {
        return id != null && storage.containsKey(id);
    }
}
