package org.example.infrastructure.inmemory;

import org.example.domain.entities.CarModel;
import org.example.domain.enums.NodeType;
import org.example.domain.repository.CarModelRepository;
import org.example.domain.valueobjects.CarModelId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;

@Repository
@Profile("inmemory")
public class InMemoryCarModelRepository implements CarModelRepository {

    private final Map<CarModelId, CarModel> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<CarModel> findById(CarModelId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<CarModel> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public void save(CarModel model) {
        storage.put(model.getId(), model);
    }

    @Override
    public void deleteById(CarModelId id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(CarModelId id) {
        return id != null && storage.containsKey(id);
    }

    @Override
    public List<CarModel> findBaseConfigurations(String brand, Set<NodeType> nodes) {
        return storage.values().stream()
                .filter(model -> brand == null || brand.isBlank() || model.getBrand().equalsIgnoreCase(brand))
                .filter(model -> nodes == null || nodes.isEmpty() || model.getRequiredNodes().containsAll(nodes))
                .toList();
    }
}
