package org.example.application.abstraction;

import org.example.application.dto.request.CreateTestDriveRequestCommand;
import org.example.application.dto.request.GetTestDriveRequestsQuery;
import org.example.application.dto.response.TestDriveRequestResponse;

import java.util.List;
import java.util.UUID;

public interface TestDriveUseCase {

    TestDriveRequestResponse createRequest(CreateTestDriveRequestCommand command);

    List<TestDriveRequestResponse> getRequests(GetTestDriveRequestsQuery query);

    void addCarToPool(UUID carId);

    void removeCarFromPool(UUID carId);

    void deleteRequest(UUID requestId);
}

