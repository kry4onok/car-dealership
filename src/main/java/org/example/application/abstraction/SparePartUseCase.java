package org.example.application.abstraction;

import org.example.application.dto.request.CreateSparePartCommand;
import org.example.application.dto.request.UpdateSparePartCommand;
import org.example.application.dto.response.SparePartResponse;

import java.util.List;
import java.util.UUID;

public interface SparePartUseCase {

    SparePartResponse createSparePart(CreateSparePartCommand command);

    SparePartResponse updateSparePart(UpdateSparePartCommand command);

    List<SparePartResponse> getSpareParts();

    SparePartResponse getSparePartById(UUID sparePartId);

    void deleteSparePart(UUID sparePartId);
}

