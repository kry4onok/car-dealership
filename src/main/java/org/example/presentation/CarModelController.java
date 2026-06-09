package org.example.presentation;

import jakarta.validation.Valid;
import org.example.application.abstraction.CarModelUseCase;
import org.example.application.dto.request.CreateCarModelCommand;
import org.example.application.dto.request.UpdateCarModelCommand;
import org.example.application.dto.response.CarModelResponse;
import org.example.domain.enums.NodeType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/car-models")
public class CarModelController {

    private final CarModelUseCase carModelUseCase;

    public CarModelController(CarModelUseCase carModelUseCase) {
        this.carModelUseCase = carModelUseCase;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CarModelResponse create(@RequestBody @Valid CreateCarModelCommand command) {
        return carModelUseCase.createCarModel(command);
    }

    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public CarModelResponse update(@RequestBody @Valid UpdateCarModelCommand command) {
        return carModelUseCase.updateCarModel(command);
    }

    @GetMapping("/{carModelId}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public CarModelResponse getById(@PathVariable UUID carModelId) {
        return carModelUseCase.getCarModelById(carModelId);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarModelResponse> getAll() {
        return carModelUseCase.getCarModels();
    }

    @GetMapping("/base")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarModelResponse> findBaseConfigurations(
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) Set<NodeType> nodes
    ) {
        if (nodes == null) nodes = Set.of();
        return carModelUseCase.findBaseConfigurations(brand, nodes);
    }

    @DeleteMapping("/{carModelId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable UUID carModelId) {
        carModelUseCase.deleteCarModel(carModelId);
    }
}

