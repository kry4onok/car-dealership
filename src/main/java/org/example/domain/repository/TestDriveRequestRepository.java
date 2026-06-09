package org.example.domain.repository;

import org.example.domain.entities.TestDriveRequest;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;

import java.util.List;
import java.util.Optional;

public interface TestDriveRequestRepository {

    Optional<TestDriveRequest> findById(TestDriveRequestId id);

    List<TestDriveRequest> findAll();

    void save(TestDriveRequest request);

    void deleteById(TestDriveRequestId id);

    boolean existsById(TestDriveRequestId id);

    List<TestDriveRequest> findByCustomerId(UserId customerId);
}