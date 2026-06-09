package org.example.application.service;

import jakarta.transaction.Transactional;
import org.example.application.dto.request.CreateSparePartCommand;
import org.example.application.dto.request.UpdateSparePartCommand;
import org.example.application.dto.response.SparePartResponse;
import org.example.application.mapper.SparePartMapper;
import org.example.application.abstraction.SparePartUseCase;
import org.example.domain.entities.SparePart;
import org.example.domain.exception.EntityNotFoundException;
import org.example.domain.repository.SparePartRepository;
import org.example.domain.valueobjects.SparePartId;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional
public class SparePartService implements SparePartUseCase {

    private final SparePartRepository sparePartRepository;
    private final SparePartMapper sparePartMapper;

    public SparePartService(
            SparePartRepository sparePartRepository,
            SparePartMapper sparePartMapper
    ) {
        this.sparePartRepository = Objects.requireNonNull(sparePartRepository, "sparePartRepository cannot be null");
        this.sparePartMapper = Objects.requireNonNull(sparePartMapper, "sparePartMapper cannot be null");
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public SparePartResponse createSparePart(CreateSparePartCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        SparePart sparePart = sparePartMapper.toNewSparePart(SparePartId.generateId(), command);
        sparePartRepository.save(sparePart);

        return sparePartMapper.toResponse(sparePart);
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public SparePartResponse updateSparePart(UpdateSparePartCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        SparePartId sparePartId = new SparePartId(command.sparePartId());

        sparePartRepository.findById(sparePartId)
                .orElseThrow(() -> new EntityNotFoundException("Spare part not found"));

        SparePart updated = sparePartMapper.toUpdatedSparePart(sparePartId, command);
        sparePartRepository.save(updated);

        return sparePartMapper.toResponse(updated);
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public List<SparePartResponse> getSpareParts() {

        return sparePartRepository.findAll().stream()
                .map(sparePartMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public SparePartResponse getSparePartById(UUID sparePartId) {
        Objects.requireNonNull(sparePartId, "sparePartId cannot be null");

        SparePart sparePart = sparePartRepository.findById(new SparePartId(sparePartId))
                .orElseThrow(() -> new EntityNotFoundException("Spare part not found"));

        return sparePartMapper.toResponse(sparePart);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteSparePart(UUID sparePartId) {
        Objects.requireNonNull(sparePartId, "sparePartId cannot be null");


        SparePartId id = new SparePartId(sparePartId);

        if (!sparePartRepository.existsById(id)) {
            throw new EntityNotFoundException("Spare part not found");
        }

        sparePartRepository.deleteById(id);
    }
}
