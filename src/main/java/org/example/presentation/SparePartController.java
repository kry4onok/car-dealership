package org.example.presentation;

import jakarta.validation.Valid;
import org.example.application.abstraction.SparePartUseCase;
import org.example.application.dto.request.CreateSparePartCommand;
import org.example.application.dto.request.UpdateSparePartCommand;
import org.example.application.dto.response.SparePartResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/spare-parts")
public class SparePartController {

    private final SparePartUseCase sparePartUseCase;

    public SparePartController(SparePartUseCase sparePartUseCase) {
        this.sparePartUseCase = sparePartUseCase;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public SparePartResponse create(@RequestBody @Valid CreateSparePartCommand command) {
        return sparePartUseCase.createSparePart(command);
    }

    @PutMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public SparePartResponse update(@RequestBody @Valid UpdateSparePartCommand command) {
        return sparePartUseCase.updateSparePart(command);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public List<SparePartResponse> getAll() {
        return sparePartUseCase.getSpareParts();
    }

    @GetMapping("/{sparePartId}")
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'ADMIN')")
    public SparePartResponse getById(@PathVariable UUID sparePartId) {
        return sparePartUseCase.getSparePartById(sparePartId);
    }

    @DeleteMapping("/{sparePartId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable UUID sparePartId) {
        sparePartUseCase.deleteSparePart(sparePartId);
    }
}

