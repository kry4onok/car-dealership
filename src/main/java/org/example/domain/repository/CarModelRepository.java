package org.example.domain.repository;

import org.example.domain.entities.CarModel;
import org.example.domain.enums.NodeType;
import org.example.domain.valueobjects.CarModelId;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CarModelRepository {

    Optional<CarModel> findById(CarModelId id);

    List<CarModel> findAll();

    void save(CarModel model);

    void deleteById(CarModelId id);

    boolean existsById(CarModelId id);

    List<CarModel> findBaseConfigurations(String brand, Set<NodeType> nodes);
}
