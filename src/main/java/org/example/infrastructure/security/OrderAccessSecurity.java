package org.example.infrastructure.security;

import org.example.domain.enums.Role;
import org.example.domain.repository.CustomOrderRepository;
import org.example.domain.repository.InStockOrderRepository;
import org.example.domain.valueobjects.OrderId;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("orderAccessSecurity")
public class OrderAccessSecurity {

    private final CurrentUserProvider currentUserProvider;
    private final InStockOrderRepository inStockOrderRepository;
    private final CustomOrderRepository customOrderRepository;

    public OrderAccessSecurity(
            CurrentUserProvider currentUserProvider,
            InStockOrderRepository inStockOrderRepository,
            CustomOrderRepository customOrderRepository
    ) {
        this.currentUserProvider = currentUserProvider;
        this.inStockOrderRepository = inStockOrderRepository;
        this.customOrderRepository = customOrderRepository;
    }

    public boolean canReadInStockOrder(UUID orderId) {
        if (currentUserProvider.hasAnyRole(Role.ADMIN, Role.MANAGER)) {
            return true;
        }
        if (!currentUserProvider.hasRole(Role.USER)) {
            return false;
        }

        return inStockOrderRepository.findById(new OrderId(orderId))
                .map(order -> order.getCustomerId().equals(currentUserProvider.currentUserId()))
                .orElse(false);
    }

    public boolean canReadCustomOrder(UUID orderId) {
        if (currentUserProvider.hasAnyRole(Role.ADMIN, Role.MANAGER)) {
            return true;
        }
        if (!currentUserProvider.hasRole(Role.USER)) {
            return false;
        }

        return customOrderRepository.findById(new OrderId(orderId))
                .map(order -> order.getCustomerId().equals(currentUserProvider.currentUserId()))
                .orElse(false);
    }
}

