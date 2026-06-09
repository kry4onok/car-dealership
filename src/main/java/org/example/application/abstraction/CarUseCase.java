package org.example.application.abstraction;

import org.example.application.dto.request.CarSearchQuery;
import org.example.application.dto.request.CreateCarCommand;
import org.example.application.dto.request.GetCarsQuery;
import org.example.application.dto.request.UpdateCarCommand;
import org.example.application.dto.response.CarListItemResponse;
import org.example.application.dto.response.CarResponse;

import java.util.List;
import java.util.UUID;

public interface CarUseCase {

    CarResponse getCarById(UUID carId);

    List<CarListItemResponse> findAvailableCars(CarSearchQuery query);

    CarResponse createCar(CreateCarCommand command);

    CarResponse updateCar(UpdateCarCommand command);

    List<CarListItemResponse> getCars(GetCarsQuery query);

    void deleteCar(UUID carId);
}

