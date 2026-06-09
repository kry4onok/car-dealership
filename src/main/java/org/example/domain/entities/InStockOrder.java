package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.enums.InStockOrderStatus;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;

import java.util.Objects;

public class InStockOrder {

    @Getter
    private final OrderId id;

    @Getter
    private final UserId customerId;

    @Getter
    private final UserId managerId;

    @Getter
    private final CarId carId;

    @Getter
    private InStockOrderStatus status;

    public InStockOrder(OrderId id, UserId customerId, UserId managerId, CarId carId) {
        this.id = Objects.requireNonNull(id, "Order.id cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "Order.customerId cannot be null");
        this.managerId = Objects.requireNonNull(managerId, "Order.managerId cannot be null");
        this.carId = Objects.requireNonNull(carId, "Order.carId cannot be null");
        this.status = InStockOrderStatus.CREATED;
    }

    public InStockOrder(OrderId id, UserId customerId, UserId managerId, CarId carId, InStockOrderStatus status) {
        this.id = Objects.requireNonNull(id, "Order.id cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "Order.customerId cannot be null");
        this.managerId = Objects.requireNonNull(managerId, "Order.managerId cannot be null");
        this.carId = Objects.requireNonNull(carId, "Order.carId cannot be null");
        this.status = Objects.requireNonNull(status, "Order.status cannot be null");
    }

    public void approveByManager() {
        require(InStockOrderStatus.CREATED, "approveByManager");
        this.status = InStockOrderStatus.APPROVED_BY_MANAGER;
    }

    public void markWaitingPayment() {
        require(InStockOrderStatus.APPROVED_BY_MANAGER, "markWaitingPayment");
        this.status = InStockOrderStatus.WAITING_PAYMENT;
    }

    public void pay() {
        require(InStockOrderStatus.WAITING_PAYMENT, "pay");
        this.status = InStockOrderStatus.PAID;
    }

    public void markReadyToDeliver() {
        require(InStockOrderStatus.PAID, "markReadyToDeliver");
        this.status = InStockOrderStatus.READY_TO_DELIVER;
    }

    public void complete() {
        require(InStockOrderStatus.READY_TO_DELIVER, "complete");
        this.status = InStockOrderStatus.COMPLETED;
    }

    public void cancel() {
        if (status == InStockOrderStatus.COMPLETED) {
            throw new DomainValidationException("Cannot cancel completed order: " + id.value());
        }
        this.status = InStockOrderStatus.CANCELLED;
    }

    private void require(InStockOrderStatus expected, String action) {
        if (this.status != expected) {
            throw new DomainValidationException(
                    "Invalid status for " + action + ": expected=" + expected + ", actual=" + status
            );
        }
    }
}
