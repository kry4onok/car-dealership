package org.example.infrastructure.jpa.mapper;

import org.example.domain.entities.TestDriveRequest;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.jpa.entity.TestDriveRequestJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = PersistenceValueMapper.class)
public interface TestDriveRequestJpaMapper {

    default TestDriveRequest toDomain(TestDriveRequestJpaEntity entity) {
        if (entity == null) return null;
        return new TestDriveRequest(
                new TestDriveRequestId(entity.getId()),
                new UserId(entity.getCustomerId()),
                new CarId(entity.getCarId()),
                entity.getStartsAt(),
                entity.getStatus()
        );
    }

    @Mapping(target = "id", source = "id")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "carId", source = "carId")
    @Mapping(target = "startsAt", source = "startsAt")
    @Mapping(target = "status", source = "status")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "removed", ignore = true)
    TestDriveRequestJpaEntity toEntity(TestDriveRequest request);
}
