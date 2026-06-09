package org.example.infrastructure.inmemory;

import org.example.domain.entities.TestDriveRequest;
import org.example.domain.repository.TestDriveRequestRepository;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
@Profile("inmemory")
public class InMemoryTestDriveRequestRepository implements TestDriveRequestRepository {

    private final Map<TestDriveRequestId, TestDriveRequest> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<TestDriveRequest> findById(TestDriveRequestId id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<TestDriveRequest> findAll() {
        return storage.values().stream().toList();
    }

    @Override
    public void save(TestDriveRequest request) {
        storage.put(request.getId(), request);
    }

    @Override
    public void deleteById(TestDriveRequestId id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(TestDriveRequestId id) {
        return id != null && storage.containsKey(id);
    }

    @Override
    public List<TestDriveRequest> findByCustomerId(UserId customerId) {
        if (customerId == null) return List.of();

        return storage.values().stream()
                .filter(request -> request.getCustomerId().equals(customerId))
                .toList();
    }
}
