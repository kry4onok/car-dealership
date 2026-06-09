package org.example.presentation;

import jakarta.validation.Valid;
import org.example.application.abstraction.OrderUseCase;
import org.example.application.dto.request.CreateCustomOrderCommand;
import org.example.application.dto.request.CreateInStockOrderCommand;
import org.example.application.dto.request.GetCustomOrdersQuery;
import org.example.application.dto.request.GetInStockOrdersQuery;
import org.example.application.dto.request.UpdateCustomOrderStatusCommand;
import org.example.application.dto.request.UpdateInStockOrderStatusCommand;
import org.example.application.dto.response.CustomOrderResponse;
import org.example.application.dto.response.InStockOrderResponse;
import org.example.domain.valueobjects.OrderId;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderUseCase orderUseCase;

    public OrderController(OrderUseCase orderUseCase) {
        this.orderUseCase = orderUseCase;
    }

    @PostMapping("/in-stock")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public InStockOrderResponse createInStock(@RequestBody @Valid CreateInStockOrderCommand command) {
        return orderUseCase.createInStockOrder(command);
    }

    @PostMapping("/custom")
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public CustomOrderResponse createCustom(@RequestBody @Valid CreateCustomOrderCommand command) {
        return orderUseCase.createCustomOrder(command);
    }

    @GetMapping("/in-stock")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public List<InStockOrderResponse> getInStock(@ModelAttribute GetInStockOrdersQuery query) {
        return orderUseCase.getInStockOrders(query);
    }

    @GetMapping("/in-stock/{orderId}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public InStockOrderResponse getInStockById(@PathVariable UUID orderId) {
        return orderUseCase.getInStockOrderById(new OrderId(orderId));
    }

    @GetMapping("/custom")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public List<CustomOrderResponse> getCustom(@ModelAttribute GetCustomOrdersQuery query) {
        return orderUseCase.getCustomOrders(query);
    }

    @GetMapping("/custom/{orderId}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public CustomOrderResponse getCustomById(@PathVariable UUID orderId) {
        return orderUseCase.getCustomOrderById(new OrderId(orderId));
    }

    @PatchMapping("/in-stock/status")
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockOrderResponse updateInStockStatus(@RequestBody @Valid UpdateInStockOrderStatusCommand command) {
        return orderUseCase.updateInStockOrderStatus(command);
    }

    @PatchMapping("/custom/status")
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'MANAGER', 'ADMIN')")
    public CustomOrderResponse updateCustomStatus(@RequestBody @Valid UpdateCustomOrderStatusCommand command) {
        return orderUseCase.updateCustomOrderStatus(command);
    }

    @DeleteMapping("/in-stock/{orderId}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public void deleteInStock(@PathVariable UUID orderId) {
        orderUseCase.deleteInStockOrder(new OrderId(orderId));
    }

    @DeleteMapping("/custom/{orderId}")
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public void deleteCustom(@PathVariable UUID orderId) {
        orderUseCase.deleteCustomOrder(new OrderId(orderId));
    }
}

