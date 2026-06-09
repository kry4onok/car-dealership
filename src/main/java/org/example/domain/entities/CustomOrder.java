package org.example.domain.entities;

import lombok.Getter;
import org.example.domain.enums.CustomOrderStatus;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.valueobjects.Configuration;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;

import java.util.Objects;

public class CustomOrder {

    @Getter
    private final OrderId id;

    @Getter
    private final UserId customerId;

    @Getter
    private final UserId managerId;

    @Getter
    private final Configuration configuration;

    @Getter
    private final Money totalPrice;

    @Getter
    private CustomOrderStatus status;

    public CustomOrder(OrderId id,
                       UserId customerId,
                       UserId managerId,
                       Configuration configuration,
                       Money totalPrice) {
        this.id = Objects.requireNonNull(id, "Order.id cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "Order.customerId cannot be null");
        this.managerId = Objects.requireNonNull(managerId, "Order.managerId cannot be null");
        this.configuration = Objects.requireNonNull(configuration, "Order.configuration cannot be null");
        this.totalPrice = Objects.requireNonNull(totalPrice, "Order.totalPrice cannot be null");
        this.status = CustomOrderStatus.CREATED;
    }

    public CustomOrder(OrderId id,
                       UserId customerId,
                       UserId managerId,
                       Configuration configuration,
                       Money totalPrice,
                       CustomOrderStatus status) {
        this.id = Objects.requireNonNull(id, "Order.id cannot be null");
        this.customerId = Objects.requireNonNull(customerId, "Order.customerId cannot be null");
        this.managerId = Objects.requireNonNull(managerId, "Order.managerId cannot be null");
        this.configuration = Objects.requireNonNull(configuration, "Order.configuration cannot be null");
        this.totalPrice = Objects.requireNonNull(totalPrice, "Order.totalPrice cannot be null");
        this.status = Objects.requireNonNull(status, "Order.status cannot be null");
    }

    public void approveByWarehouse() {
        require(CustomOrderStatus.CREATED, "approveByWarehouse");
        this.status = CustomOrderStatus.APPROVED_BY_WAREHOUSE;
    }

    public void markWaitingPayment() {
        require(CustomOrderStatus.APPROVED_BY_WAREHOUSE, "markWaitingPayment");
        this.status = CustomOrderStatus.WAITING_PAYMENT;
    }

    public void pay() {
        require(CustomOrderStatus.WAITING_PAYMENT, "pay");
        this.status = CustomOrderStatus.PAID;
    }

    public void markWaitingDelivery() {
        require(CustomOrderStatus.PAID, "markWaitingDelivery");
        this.status = CustomOrderStatus.WAITING_DELIVERY;
    }

    public void markReadyToDeliver() {
        require(CustomOrderStatus.WAITING_DELIVERY, "markReadyToDeliver");
        this.status = CustomOrderStatus.READY_TO_DELIVER;
    }

    public void complete() {
        require(CustomOrderStatus.READY_TO_DELIVER, "complete");
        this.status = CustomOrderStatus.COMPLETED;
    }

    public void cancel() {
        if (status == CustomOrderStatus.COMPLETED) {
            throw new DomainValidationException("Cannot cancel completed order: " + id.value());
        }
        this.status = CustomOrderStatus.CANCELLED;
    }

    private void require(CustomOrderStatus expected, String action) {
        if (this.status != expected) {
            throw new DomainValidationException(
                    "Invalid status for " + action + ": expected=" + expected + ", actual=" + status
            );
        }
    }
}
