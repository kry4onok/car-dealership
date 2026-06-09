package org.example.domain;

import org.example.domain.entities.Car;
import org.example.domain.entities.CarModel;
import org.example.domain.entities.ComponentOption;
import org.example.domain.entities.CustomOrder;
import org.example.domain.entities.TestDriveRequest;
import org.example.domain.enums.*;
import org.example.domain.exception.DomainValidationException;
import org.example.application.service.CarConfigurator;
import org.example.domain.valueobjects.*;
import org.example.infrastructure.inmemory.InMemoryOptionCatalog;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DomainUnitTest {

    @Test
    void moneyAdd_shouldReturnSum() {
        Money first = new Money(new BigDecimal("100.00"));
        Money second = new Money(new BigDecimal("20.00"));

        Money result = first.add(second);

        assertEquals(new BigDecimal("120.00"), result.value());
    }

    @Test
    void moneySubtract_whenResultWouldBeNegative_shouldThrow() {
        Money first = new Money(new BigDecimal("50.00"));
        Money second = new Money(new BigDecimal("70.00"));

        assertThrows(DomainValidationException.class, () -> first.subtract(second));
    }

    @Test
    void configurationWithOption_shouldReturnNewInstanceAndKeepOriginalUnchanged() {
        CarModelId modelId = CarModelId.generateId();
        OptionId wheelOptionId = OptionId.generateId();

        Configuration original = Configuration.empty(modelId);
        Configuration updated = original.withOption(NodeType.WHEEL, wheelOptionId);

        assertNull(original.get(NodeType.WHEEL));
        assertEquals(wheelOptionId, updated.get(NodeType.WHEEL));
        assertNotSame(original, updated);
    }

    @Test
    void carReserve_whenAvailable_shouldChangeStatusToReserved() {
        Car car = createAvailableCar();

        car.reserve();

        assertEquals(CarStatus.RESERVED, car.getStatus());
    }

    @Test
    void carConstructor_shouldKeepAvailableForTestDriveOnlyWhenStatusAvailable() {
        Car availableCar = new Car(
                CarId.generateId(),
                CarModelId.generateId(),
                BodyType.SEDAN,
                FuelType.PETROL,
                DriveType.FWD,
                GearBoxType.AUTOMATIC,
                Color.BLACK,
                150,
                2.0,
                new Money(new BigDecimal("35000.00")),
                CarStatus.AVAILABLE,
                true
        );

        assertTrue(availableCar.isAvailableForTestDrive());

        Car reservedCar = new Car(
                CarId.generateId(),
                CarModelId.generateId(),
                BodyType.SEDAN,
                FuelType.PETROL,
                DriveType.FWD,
                GearBoxType.AUTOMATIC,
                Color.BLACK,
                150,
                2.0,
                new Money(new BigDecimal("35000.00")),
                CarStatus.RESERVED,
                true
        );

        assertFalse(reservedCar.isAvailableForTestDrive());
    }

    @Test
    void carMarkSold_shouldSetStatusSoldAndDisableTestDrive() {
        Car car = createAvailableCar();
        car.enableTestDrive();
        car.reserve();

        car.markSold();

        assertEquals(CarStatus.SOLD, car.getStatus());
        assertFalse(car.isAvailableForTestDrive());
    }

    @Test
    void carEnableTestDrive_whenCarIsNotAvailable_shouldThrow() {
        Car car = createAvailableCar();
        car.reserve();

        assertThrows(DomainValidationException.class, car::enableTestDrive);
    }

    @Test
    void carModelConstructor_whenRequiredNodeMissingInBaseOptions_shouldThrow() {
        CarModelId modelId = CarModelId.generateId();

        EnumSet<NodeType> requiredNodes = EnumSet.of(NodeType.WHEEL);
        EnumMap<NodeType, OptionId> baseOptions = new EnumMap<>(NodeType.class);

        assertThrows(DomainValidationException.class, () -> new CarModel(
                modelId,
                new Money(new BigDecimal("30000.00")),
                "Toyota",
                2024,
                "Comfort",
                "Camry",
                BodyType.SEDAN,
                new EngineCharacteristics(200, 2.5, FuelType.PETROL),
                DriveType.FWD,
                requiredNodes,
                baseOptions
        ));
    }

    @Test
    void customOrder_shouldGoThroughHappyPathToCompleted() {
        CustomOrder order = new CustomOrder(
                OrderId.generateId(),
                UserId.generateId(),
                UserId.generateId(),
                Configuration.empty(CarModelId.generateId()),
                new Money(new BigDecimal("50000.00"))
        );

        order.approveByWarehouse();
        order.markWaitingPayment();
        order.pay();
        order.markWaitingDelivery();
        order.markReadyToDeliver();
        order.complete();

        assertEquals(CustomOrderStatus.COMPLETED, order.getStatus());
    }

    @Test
    void testDriveRequestCancel_whenApproved_shouldThrow() {
        TestDriveRequest request = new TestDriveRequest(
                TestDriveRequestId.generateId(),
                UserId.generateId(),
                CarId.generateId(),
                LocalDateTime.now().plusDays(1)
        );
        request.approve();

        assertThrows(DomainValidationException.class, request::cancel);
    }

    @Test
    void carConfiguratorCalculateFinalPrice_shouldAddSelectedOptionsPrice() {
        CarModelId modelId = CarModelId.generateId();

        OptionId wheelOptionId = OptionId.generateId();
        OptionId interiorOptionId = OptionId.generateId();

        EnumSet<NodeType> requiredNodes = EnumSet.of(NodeType.WHEEL, NodeType.INTERIOR);
        EnumMap<NodeType, OptionId> baseOptions = new EnumMap<>(NodeType.class);
        baseOptions.put(NodeType.WHEEL, wheelOptionId);
        baseOptions.put(NodeType.INTERIOR, interiorOptionId);

        CarModel model = new CarModel(
                modelId,
                new Money(new BigDecimal("100000.00")),
                "BMW",
                2025,
                "M Sport",
                "X5",
                BodyType.SUV,
                new EngineCharacteristics(300, 3.0, FuelType.PETROL),
                DriveType.AWD,
                requiredNodes,
                baseOptions
        );

        Configuration config = new Configuration(modelId, Map.of(
                NodeType.WHEEL, wheelOptionId,
                NodeType.INTERIOR, interiorOptionId
        ));

        ComponentOption wheel = new ComponentOption(
                wheelOptionId,
                NodeType.WHEEL,
                "20-inch wheels",
                new MoneyDelta(new BigDecimal("2500.00")),
                Set.of(modelId)
        );

        ComponentOption interior = new ComponentOption(
                interiorOptionId,
                NodeType.INTERIOR,
                "Leather interior",
                new MoneyDelta(new BigDecimal("3500.00")),
                Set.of(modelId)
        );

        InMemoryOptionCatalog catalog = new InMemoryOptionCatalog();
        catalog.add(wheel);
        catalog.add(interior);

        CarConfigurator configurator = new CarConfigurator();

        Money result = configurator.calculateFinalPrice(model, config, catalog);

        assertEquals(new BigDecimal("106000.00"), result.value());
    }

    private Car createAvailableCar() {
        return new Car(
                CarId.generateId(),
                CarModelId.generateId(),
                BodyType.SEDAN,
                FuelType.PETROL,
                DriveType.FWD,
                GearBoxType.AUTOMATIC,
                Color.BLACK,
                150,
                2.0,
                new Money(new BigDecimal("35000.00")),
                CarStatus.AVAILABLE,
                false
        );
    }
}
