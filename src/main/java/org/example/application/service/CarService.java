package org.example.application.service;

import jakarta.transaction.Transactional;
import org.example.application.dto.request.CarSearchQuery;
import org.example.application.dto.request.CreateCarCommand;
import org.example.application.dto.request.GetCarsQuery;
import org.example.application.dto.request.UpdateCarCommand;
import org.example.application.dto.response.CarListItemResponse;
import org.example.application.dto.response.CarResponse;
import org.example.application.mapper.CarMapper;
import org.example.application.abstraction.CarUseCase;
import org.example.domain.entities.Car;
import org.example.domain.entities.CarModel;
import org.example.domain.enums.CarStatus;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.exception.EntityNotFoundException;
import org.example.domain.repository.CarModelRepository;
import org.example.domain.repository.CarRepository;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Money;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Service
@Transactional
public class CarService implements CarUseCase {

    private final CarRepository carRepository;
    private final CarModelRepository carModelRepository;
    private final CarMapper carMapper;

    public CarService(
            CarRepository carRepository,
            CarModelRepository carModelRepository,
            CarMapper carMapper
    ) {
        this.carRepository = Objects.requireNonNull(carRepository, "carRepository cannot be null");
        this.carModelRepository = Objects.requireNonNull(carModelRepository, "carModelRepository cannot be null");
        this.carMapper = Objects.requireNonNull(carMapper, "carMapper cannot be null");
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public CarResponse getCarById(UUID carId) {
        Objects.requireNonNull(carId, "carId cannot be null");

        CarId id = new CarId(carId);

        Car car = carRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Car not found"));

        CarModel model = carModelRepository.findById(car.getModelId())
                .orElseThrow(() -> new EntityNotFoundException("Car model not found for car: " + carId));

        return carMapper.toResponse(car, model);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarListItemResponse> findAvailableCars(CarSearchQuery query) {
        Objects.requireNonNull(query, "query cannot be null");

        validateQuery(query);

        Map<CarModelId, CarModel> modelsById = carModelRepository.findAll().stream()
                .collect(Collectors.toMap(CarModel::getId, model -> model));

        return carRepository.findAll().stream()
                .filter(car -> car.getStatus() == CarStatus.AVAILABLE)
                .filter(matchesPrice(query))
                .filter(matchesBodyType(query))
                .filter(matchesFuelType(query))
                .filter(matchesEnginePower(query))
                .filter(matchesEngineVolume(query))
                .filter(matchesGearboxType(query))
                .filter(matchesDriveType(query))
                .filter(matchesColor(query))
                .filter(car -> matchesBrandAndModel(car, modelsById, query))
                .map(car -> toCarListItemResponse(car, modelsById))
                .toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public CarResponse createCar(CreateCarCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        CarModel model = carModelRepository.findById(new CarModelId(command.modelId()))
                .orElseThrow(() -> new EntityNotFoundException("Car model not found"));

        Car car = carMapper.toNewCar(CarId.generateId(), command);
        carRepository.save(car);

        return carMapper.toResponse(car, model);
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public CarResponse updateCar(UpdateCarCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        CarId carId = new CarId(command.carId());

        Car existingCar = carRepository.findById(carId)
                .orElseThrow(() -> new EntityNotFoundException("Car not found"));

        CarModel model = carModelRepository.findById(new CarModelId(command.modelId()))
                .orElseThrow(() -> new EntityNotFoundException("Car model not found"));

        Car updatedCar = carMapper.toUpdatedCar(
                carId,
                command,
                existingCar.isAvailableForTestDrive()
        );

        carRepository.save(updatedCar);

        return carMapper.toResponse(updatedCar, model);
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarListItemResponse> getCars(GetCarsQuery query) {
        Objects.requireNonNull(query, "query cannot be null");

        Map<CarModelId, CarModel> modelsById = carModelRepository.findAll().stream()
                .collect(Collectors.toMap(CarModel::getId, model -> model));

        return carRepository.findAll().stream()
                .filter(car -> query.status() == null || car.getStatus() == query.status())
                .map(car -> toCarListItemResponse(car, modelsById))
                .toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public void deleteCar(UUID carId) {
        Objects.requireNonNull(carId, "carId cannot be null");


        CarId id = new CarId(carId);

        if (!carRepository.existsById(id)) {
            throw new EntityNotFoundException("Car not found");
        }

        carRepository.deleteById(id);
    }

    private void validateQuery(CarSearchQuery query) {
        if (query.model() != null && query.brand() == null) {
            throw new DomainValidationException("Model filter can be used only together with brand filter");
        }

        if (query.minPrice() != null && query.maxPrice() != null
                && query.minPrice().compareTo(query.maxPrice()) > 0) {
            throw new DomainValidationException("minPrice cannot be greater than maxPrice");
        }

        if (query.minEnginePowerHp() != null && query.maxEnginePowerHp() != null
                && query.minEnginePowerHp() > query.maxEnginePowerHp()) {
            throw new DomainValidationException("minEnginePowerHp cannot be greater than maxEnginePowerHp");
        }

        if (query.minEngineVolumeLiters() != null && query.maxEngineVolumeLiters() != null
                && query.minEngineVolumeLiters() > query.maxEngineVolumeLiters()) {
            throw new DomainValidationException("minEngineVolumeLiters cannot be greater than maxEngineVolumeLiters");
        }
    }

    private Predicate<Car> matchesPrice(CarSearchQuery query) {
        return car -> {
            Money price = car.getPrice();

            if (query.minPrice() != null && price.compareTo(new Money(query.minPrice())) < 0) {
                return false;
            }
            if (query.maxPrice() != null && price.compareTo(new Money(query.maxPrice())) > 0) {
                return false;
            }
            return true;
        };
    }

    private Predicate<Car> matchesBodyType(CarSearchQuery query) {
        return car -> query.bodyType() == null || car.getBodyType() == query.bodyType();
    }

    private Predicate<Car> matchesFuelType(CarSearchQuery query) {
        return car -> query.fuelType() == null || car.getFuelType() == query.fuelType();
    }

    private Predicate<Car> matchesEnginePower(CarSearchQuery query) {
        return car -> {
            if (query.minEnginePowerHp() != null && car.getEnginePowerHp() < query.minEnginePowerHp()) {
                return false;
            }
            if (query.maxEnginePowerHp() != null && car.getEnginePowerHp() > query.maxEnginePowerHp()) {
                return false;
            }
            return true;
        };
    }

    private Predicate<Car> matchesEngineVolume(CarSearchQuery query) {
        return car -> {
            if (query.minEngineVolumeLiters() != null && car.getEngineVolumeLiters() < query.minEngineVolumeLiters()) {
                return false;
            }
            if (query.maxEngineVolumeLiters() != null && car.getEngineVolumeLiters() > query.maxEngineVolumeLiters()) {
                return false;
            }
            return true;
        };
    }

    private Predicate<Car> matchesGearboxType(CarSearchQuery query) {
        return car -> query.gearboxType() == null || car.getGearboxType() == query.gearboxType();
    }

    private Predicate<Car> matchesDriveType(CarSearchQuery query) {
        return car -> query.driveType() == null || car.getDriveType() == query.driveType();
    }

    private Predicate<Car> matchesColor(CarSearchQuery query) {
        return car -> query.color() == null || car.getColor() == query.color();
    }

    private boolean matchesBrandAndModel(Car car, Map<CarModelId, CarModel> modelsById, CarSearchQuery query) {
        CarModel model = modelsById.get(car.getModelId());
        if (model == null) {
            return false;
        }

        if (query.brand() != null && !model.getBrand().equalsIgnoreCase(query.brand())) {
            return false;
        }

        return query.model() == null || model.getName().equalsIgnoreCase(query.model());
    }

    private CarListItemResponse toCarListItemResponse(Car car, Map<CarModelId, CarModel> modelsById) {
        CarModel model = modelsById.get(car.getModelId());

        if (model == null) {
            throw new DomainValidationException("Car model not found for car: " + car.getId().value());
        }

        return carMapper.toListItemResponse(car, model);
    }
}
