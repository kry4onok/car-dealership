package org.example.application.abstraction;

import org.example.application.dto.request.CreateCustomOrderCommand;
import org.example.application.dto.request.CreateInStockOrderCommand;
import org.example.application.dto.request.GetCustomOrdersQuery;
import org.example.application.dto.request.GetInStockOrdersQuery;
import org.example.application.dto.request.UpdateCustomOrderStatusCommand;
import org.example.application.dto.request.UpdateInStockOrderStatusCommand;
import org.example.application.dto.response.CustomOrderResponse;
import org.example.application.dto.response.InStockOrderResponse;
import org.example.domain.valueobjects.OrderId;

import java.util.List;

public interface OrderUseCase {

    InStockOrderResponse createInStockOrder(CreateInStockOrderCommand command);

    CustomOrderResponse createCustomOrder(CreateCustomOrderCommand command);

    List<InStockOrderResponse> getInStockOrders(GetInStockOrdersQuery query);

    InStockOrderResponse getInStockOrderById(OrderId orderId);

    List<CustomOrderResponse> getCustomOrders(GetCustomOrdersQuery query);

    CustomOrderResponse getCustomOrderById(OrderId orderId);

    InStockOrderResponse updateInStockOrderStatus(UpdateInStockOrderStatusCommand command);

    CustomOrderResponse updateCustomOrderStatus(UpdateCustomOrderStatusCommand command);

    void deleteInStockOrder(OrderId orderId);

    void deleteCustomOrder(OrderId orderId);
}

