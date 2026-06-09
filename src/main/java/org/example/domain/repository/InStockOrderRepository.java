package org.example.domain.repository;

import org.example.domain.entities.InStockOrder;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;

import java.util.List;
import java.util.Optional;

public interface InStockOrderRepository {

    Optional<InStockOrder> findById(OrderId id);

    List<InStockOrder> findAll();

    void save(InStockOrder order);

    void deleteById(OrderId id);

    boolean existsById(OrderId id);

    List<InStockOrder> findByCustomerId(UserId customerId);

    List<InStockOrder> findByManagerId(UserId managerId);
}