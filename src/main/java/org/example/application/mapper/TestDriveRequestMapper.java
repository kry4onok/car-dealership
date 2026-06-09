package org.example.application.mapper;

import org.example.application.dto.response.TestDriveRequestResponse;
import org.example.domain.entities.TestDriveRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface TestDriveRequestMapper {

    @Mapping(target = "requestId", source = "id")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "carId", source = "carId")
    @Mapping(target = "status", expression = "java(request.getStatus().name())")
    TestDriveRequestResponse toResponse(TestDriveRequest request);
}
