package org.example.application.service;

import jakarta.transaction.Transactional;
import org.example.application.dto.request.CreateTestDriveRequestCommand;
import org.example.application.dto.request.GetTestDriveRequestsQuery;
import org.example.application.dto.response.TestDriveRequestResponse;
import org.example.application.mapper.TestDriveRequestMapper;
import org.example.application.abstraction.TestDriveUseCase;
import org.example.domain.entities.Car;
import org.example.domain.entities.TestDriveRequest;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.exception.EntityNotFoundException;
import org.example.domain.repository.CarRepository;
import org.example.domain.repository.TestDriveRequestRepository;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.security.CurrentUserProvider;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@Transactional
public class TestDriveService implements TestDriveUseCase {

    private final CarRepository carRepository;
    private final TestDriveRequestRepository testDriveRequestRepository;
    private final TestDriveRequestMapper testDriveRequestMapper;
    private final CurrentUserProvider currentUserProvider;

    public TestDriveService(
            CarRepository carRepository,
            TestDriveRequestRepository testDriveRequestRepository,
            TestDriveRequestMapper testDriveRequestMapper,
            CurrentUserProvider currentUserProvider
    ) {
        this.carRepository = Objects.requireNonNull(carRepository, "carRepository cannot be null");
        this.testDriveRequestRepository = Objects.requireNonNull(testDriveRequestRepository, "testDriveRequestRepository cannot be null");
        this.testDriveRequestMapper = Objects.requireNonNull(testDriveRequestMapper, "testDriveRequestMapper cannot be null");
        this.currentUserProvider = Objects.requireNonNull(currentUserProvider, "currentUserProvider cannot be null");
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public TestDriveRequestResponse createRequest(CreateTestDriveRequestCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        UserId customerId = currentUserProvider.currentUserId();

        CarId carId = new CarId(command.carId());

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new EntityNotFoundException("Car not found"));

        if (!car.isAvailableForTestDrive()) {
            throw new DomainValidationException("Car is not available for test drive");
        }

        if (command.startsAt().isBefore(LocalDateTime.now())) {
            throw new DomainValidationException("Test drive date cannot be in the past");
        }

        TestDriveRequest request = new TestDriveRequest(
                TestDriveRequestId.generateId(),
                customerId,
                carId,
                command.startsAt()
        );

        testDriveRequestRepository.save(request);

        return testDriveRequestMapper.toResponse(request);
    }

    @Override
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public List<TestDriveRequestResponse> getRequests(GetTestDriveRequestsQuery query) {
        Objects.requireNonNull(query, "query cannot be null");

        return testDriveRequestRepository.findAll().stream()
                .filter(request -> query.customerId() == null || request.getCustomerId().equals(new UserId(query.customerId())))
                .filter(request -> query.status() == null || request.getStatus() == query.status())
                .map(testDriveRequestMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void addCarToPool(UUID carId) {
        Objects.requireNonNull(carId, "carId cannot be null");

        Car car = carRepository.findById(new CarId(carId))
                .orElseThrow(() -> new EntityNotFoundException("Car not found"));

        car.enableTestDrive();
        carRepository.save(car);
    }

    @Override
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public void removeCarFromPool(UUID carId) {
        Objects.requireNonNull(carId, "carId cannot be null");

        Car car = carRepository.findById(new CarId(carId))
                .orElseThrow(() -> new EntityNotFoundException("Car not found"));

        car.disableTestDrive();
        carRepository.save(car);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteRequest(UUID requestId) {
        Objects.requireNonNull(requestId, "requestId cannot be null");


        TestDriveRequestId id = new TestDriveRequestId(requestId);

        if (!testDriveRequestRepository.existsById(id)) {
            throw new EntityNotFoundException("Test drive request not found");
        }

        testDriveRequestRepository.deleteById(id);
    }
}
