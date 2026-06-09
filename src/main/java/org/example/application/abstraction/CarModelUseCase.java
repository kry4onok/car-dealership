package org.example.application.abstraction;

import org.example.application.dto.request.CreateCarModelCommand;
import org.example.application.dto.request.UpdateCarModelCommand;
import org.example.application.dto.response.CarModelResponse;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.example.domain.enums.NodeType;

public interface CarModelUseCase {

    CarModelResponse createCarModel(CreateCarModelCommand command);

    CarModelResponse updateCarModel(UpdateCarModelCommand command);

    List<CarModelResponse> getCarModels();

    CarModelResponse getCarModelById(UUID carModelId);

    List<CarModelResponse> findBaseConfigurations(String brand, Set<NodeType> nodes);

    void deleteCarModel(UUID carModelId);
}
