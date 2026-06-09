package org.example.presentation;

import jakarta.validation.Valid;
import org.example.application.abstraction.CarUseCase;
import org.example.application.dto.request.CarSearchQuery;
import org.example.application.dto.request.CreateCarCommand;
import org.example.application.dto.request.GetCarsQuery;
import org.example.application.dto.request.UpdateCarCommand;
import org.example.application.dto.response.CarListItemResponse;
import org.example.application.dto.response.CarResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarUseCase carUseCase;

    public CarController(CarUseCase carUseCase) {
        this.carUseCase = carUseCase;
    }

    @GetMapping("/{carId}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public CarResponse getById(@PathVariable UUID carId) {
        return carUseCase.getCarById(carId);
    }

    @GetMapping("/available")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarListItemResponse> findAvailable(@ModelAttribute CarSearchQuery query) {
        return carUseCase.findAvailableCars(query);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public List<CarListItemResponse> getCars(@ModelAttribute GetCarsQuery query) {
        return carUseCase.getCars(query);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public CarResponse create(@RequestBody @Valid CreateCarCommand command) {
        return carUseCase.createCar(command);
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public CarResponse update(@RequestBody @Valid UpdateCarCommand command) {
        return carUseCase.updateCar(command);
    }

    @DeleteMapping("/{carId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable UUID carId) {
        carUseCase.deleteCar(carId);
    }
}

