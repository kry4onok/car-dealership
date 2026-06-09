package org.example.infrastructure.inmemory;

import org.example.domain.entities.Car;
import org.example.domain.enums.CarStatus;
import org.example.domain.repository.CarRepository;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("inmemory")
public class InMemoryCarRepository implements CarRepository {

    private final Map<CarId, Car> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<Car> findById(CarId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<Car> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public void save(Car car) {
        storage.put(car.getId(), car);
    }

    @Override
    public void deleteById(CarId id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(CarId id) {
        return id != null && storage.containsKey(id);
    }

    @Override
    public List<Car> findByModelId(CarModelId modelId) {
        if (modelId == null) return List.of();

        return storage.values().stream()
                .filter(car -> car.getModelId().equals(modelId))
                .toList();
    }

    @Override
    public List<Car> findByStatus(CarStatus status) {
        if (status == null) return List.of();

        return storage.values().stream()
                .filter(car -> car.getStatus() == status)
                .toList();
    }
}
