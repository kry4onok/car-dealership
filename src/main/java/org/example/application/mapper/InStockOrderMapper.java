package org.example.application.mapper;

import org.example.application.dto.response.InStockOrderResponse;
import org.example.domain.entities.InStockOrder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = DomainValueObjectMapper.class)
public interface InStockOrderMapper {

    @Mapping(target = "orderId", source = "id")
    @Mapping(target = "carId", source = "carId")
    @Mapping(target = "customerId", source = "customerId")
    @Mapping(target = "managerId", source = "managerId")
    @Mapping(target = "status", expression = "java(order.getStatus().name())")
    InStockOrderResponse toResponse(InStockOrder order);
}
