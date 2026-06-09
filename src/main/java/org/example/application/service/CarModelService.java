package org.example.application.service;

import jakarta.transaction.Transactional;
import org.example.application.dto.request.CreateCarModelCommand;
import org.example.application.dto.request.UpdateCarModelCommand;
import org.example.application.dto.response.CarModelResponse;
import org.example.application.mapper.CarModelMapper;
import org.example.application.abstraction.CarModelUseCase;
import org.example.domain.entities.CarModel;
import org.example.domain.enums.NodeType;
import org.example.domain.exception.EntityNotFoundException;
import org.example.domain.repository.CarModelRepository;
import org.example.domain.valueobjects.CarModelId;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Service
@Transactional
public class CarModelService implements CarModelUseCase {

    private final CarModelRepository carModelRepository;
    private final CarModelMapper carModelMapper;

    public CarModelService(
            CarModelRepository carModelRepository,
            CarModelMapper carModelMapper
    ) {
        this.carModelRepository = Objects.requireNonNull(carModelRepository, "carModelRepository cannot be null");
        this.carModelMapper = Objects.requireNonNull(carModelMapper, "carModelMapper cannot be null");
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public CarModelResponse createCarModel(CreateCarModelCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        CarModel model = carModelMapper.toNewCarModel(CarModelId.generateId(), command);
        carModelRepository.save(model);

        return carModelMapper.toResponse(model);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public CarModelResponse updateCarModel(UpdateCarModelCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        CarModelId carModelId = new CarModelId(command.carModelId());

        carModelRepository.findById(carModelId)
                .orElseThrow(() -> new EntityNotFoundException("Car model not found"));

        CarModel updated = carModelMapper.toUpdatedCarModel(carModelId, command);
        carModelRepository.save(updated);

        return carModelMapper.toResponse(updated);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarModelResponse> getCarModels() {

        return carModelRepository.findAll().stream()
                .map(carModelMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public CarModelResponse getCarModelById(UUID carModelId) {
        Objects.requireNonNull(carModelId, "carModelId cannot be null");

        CarModel model = carModelRepository.findById(new CarModelId(carModelId))
                .orElseThrow(() -> new EntityNotFoundException("Car model not found"));

        return carModelMapper.toResponse(model);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarModelResponse> findBaseConfigurations(String brand, Set<NodeType> nodes) {
        if (nodes == null) nodes = Set.of();

        return carModelRepository.findBaseConfigurations(brand, nodes).stream()
                .map(carModelMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteCarModel(UUID carModelId) {
        Objects.requireNonNull(carModelId, "carModelId cannot be null");


        CarModelId id = new CarModelId(carModelId);

        if (!carModelRepository.existsById(id)) {
            throw new EntityNotFoundException("Car model not found");
        }

        carModelRepository.deleteById(id);
    }
}
