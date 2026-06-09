package org.example.presentation;

import jakarta.validation.Valid;
import org.example.application.abstraction.TestDriveUseCase;
import org.example.application.dto.request.CreateTestDriveRequestCommand;
import org.example.application.dto.request.GetTestDriveRequestsQuery;
import org.example.application.dto.response.TestDriveRequestResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/test-drives")
public class TestDriveController {

    private final TestDriveUseCase testDriveUseCase;

    public TestDriveController(TestDriveUseCase testDriveUseCase) {
        this.testDriveUseCase = testDriveUseCase;
    }

    @PostMapping("/requests")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public TestDriveRequestResponse create(@RequestBody @Valid CreateTestDriveRequestCommand command) {
        return testDriveUseCase.createRequest(command);
    }

    @GetMapping("/requests")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public List<TestDriveRequestResponse> getRequests(@ModelAttribute GetTestDriveRequestsQuery query) {
        return testDriveUseCase.getRequests(query);
    }

    @PostMapping("/pool/{carId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void addToPool(@PathVariable UUID carId) {
        testDriveUseCase.addCarToPool(carId);
    }

    @DeleteMapping("/pool/{carId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void removeFromPool(@PathVariable UUID carId) {
        testDriveUseCase.removeCarFromPool(carId);
    }

    @DeleteMapping("/requests/{requestId}")
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteRequest(@PathVariable UUID requestId) {
        testDriveUseCase.deleteRequest(requestId);
    }
}

