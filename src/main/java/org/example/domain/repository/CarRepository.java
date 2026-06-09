package org.example.domain.repository;

import org.example.domain.entities.Car;
import org.example.domain.enums.CarStatus;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;

import java.util.List;
import java.util.Optional;

public interface CarRepository {

    Optional<Car> findById(CarId id);

    List<Car> findAll();

    void save(Car car);

    void deleteById(CarId id);

    boolean existsById(CarId id);

    List<Car> findByModelId(CarModelId modelId);

    List<Car> findByStatus(CarStatus status);
}