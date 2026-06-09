package org.example.application.mapper;

import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.CarModelId;
import org.example.domain.valueobjects.Login;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OptionId;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.SparePartId;
import org.example.domain.valueobjects.TestDriveRequestId;
import org.example.domain.valueobjects.UserId;
import org.mapstruct.Mapper;

import java.math.BigDecimal;
import java.util.UUID;

@Mapper(componentModel = "spring")
public interface DomainValueObjectMapper {

    default UUID map(UserId id) {
        return id == null ? null : id.value();
    }

    default UserId mapUserId(UUID id) {
        return id == null ? null : new UserId(id);
    }

    default UUID map(CarId id) {
        return id == null ? null : id.value();
    }

    default CarId mapCarId(UUID id) {
        return id == null ? null : new CarId(id);
    }

    default UUID map(CarModelId id) {
        return id == null ? null : id.value();
    }

    default CarModelId mapCarModelId(UUID id) {
        return id == null ? null : new CarModelId(id);
    }

    default UUID map(SparePartId id) {
        return id == null ? null : id.value();
    }

    default SparePartId mapSparePartId(UUID id) {
        return id == null ? null : new SparePartId(id);
    }

    default UUID map(OrderId id) {
        return id == null ? null : id.value();
    }

    default OrderId mapOrderId(UUID id) {
        return id == null ? null : new OrderId(id);
    }

    default UUID map(TestDriveRequestId id) {
        return id == null ? null : id.value();
    }

    default TestDriveRequestId mapTestDriveRequestId(UUID id) {
        return id == null ? null : new TestDriveRequestId(id);
    }

    default BigDecimal map(Money money) {
        return money == null ? null : money.value();
    }

    default Money mapMoney(BigDecimal value) {
        return value == null ? null : new Money(value);
    }

    default UUID map(OptionId id) {
        return id == null ? null : id.value();
    }

    default OptionId mapOptionId(UUID id) {
        return id == null ? null : new OptionId(id);
    }

    default String map(Login login) {
        return login == null ? null : login.value();
    }

    default Login mapLogin(String value) {
        return value == null ? null : new Login(value);
    }
}

