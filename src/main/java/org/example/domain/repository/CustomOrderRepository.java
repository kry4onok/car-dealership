package org.example.domain.repository;

import org.example.domain.entities.CustomOrder;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;

import java.util.List;
import java.util.Optional;

public interface CustomOrderRepository {

    Optional<CustomOrder> findById(OrderId id);

    List<CustomOrder> findAll();

    void save(CustomOrder order);

    void deleteById(OrderId id);

    boolean existsById(OrderId id);

    List<CustomOrder> findByCustomerId(UserId customerId);

    List<CustomOrder> findByManagerId(UserId managerId);
}