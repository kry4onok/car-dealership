package org.example.application.service;

import jakarta.transaction.Transactional;
import org.example.application.dto.request.CreateCustomOrderCommand;
import org.example.application.dto.request.CreateInStockOrderCommand;
import org.example.application.dto.request.GetCustomOrdersQuery;
import org.example.application.dto.request.GetInStockOrdersQuery;
import org.example.application.dto.request.UpdateCustomOrderStatusCommand;
import org.example.application.dto.request.UpdateInStockOrderStatusCommand;
import org.example.application.dto.response.CustomOrderResponse;
import org.example.application.dto.response.InStockOrderResponse;
import org.example.application.mapper.CustomOrderMapper;
import org.example.application.mapper.InStockOrderMapper;
import org.example.application.abstraction.OrderUseCase;
import org.example.domain.entities.Car;
import org.example.domain.entities.CarModel;
import org.example.domain.entities.CustomOrder;
import org.example.domain.entities.InStockOrder;
import org.example.domain.entities.User;
import org.example.domain.enums.Role;
import org.example.domain.exception.DomainValidationException;
import org.example.domain.exception.EntityNotFoundException;
import org.example.domain.repository.CarModelRepository;
import org.example.domain.repository.CarRepository;
import org.example.domain.repository.CustomOrderRepository;
import org.example.domain.repository.InStockOrderRepository;
import org.example.domain.repository.OptionCatalog;
import org.example.domain.repository.UserRepository;
import org.example.domain.valueobjects.CarId;
import org.example.domain.valueobjects.Configuration;
import org.example.domain.valueobjects.Money;
import org.example.domain.valueobjects.OrderId;
import org.example.domain.valueobjects.UserId;
import org.example.infrastructure.security.CurrentUserProvider;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class OrderService implements OrderUseCase {

    private final AccessService accessService;
    private final UserRepository userRepository;
    private final CarRepository carRepository;
    private final CarModelRepository carModelRepository;
    private final InStockOrderRepository inStockOrderRepository;
    private final CustomOrderRepository customOrderRepository;
    private final OptionCatalog optionCatalog;
    private final CarConfigurator carConfigurator;
    private final InStockOrderMapper inStockOrderMapper;
    private final CustomOrderMapper customOrderMapper;
    private final CurrentUserProvider currentUserProvider;

    public OrderService(
            AccessService accessService,
            UserRepository userRepository,
            CarRepository carRepository,
            CarModelRepository carModelRepository,
            InStockOrderRepository inStockOrderRepository,
            CustomOrderRepository customOrderRepository,
            OptionCatalog optionCatalog,
            CarConfigurator carConfigurator,
            InStockOrderMapper inStockOrderMapper,
            CustomOrderMapper customOrderMapper,
            CurrentUserProvider currentUserProvider
    ) {
        this.accessService = Objects.requireNonNull(accessService, "accessService cannot be null");
        this.userRepository = Objects.requireNonNull(userRepository, "userRepository cannot be null");
        this.carRepository = Objects.requireNonNull(carRepository, "carRepository cannot be null");
        this.carModelRepository = Objects.requireNonNull(carModelRepository, "carModelRepository cannot be null");
        this.inStockOrderRepository = Objects.requireNonNull(inStockOrderRepository, "inStockOrderRepository cannot be null");
        this.customOrderRepository = Objects.requireNonNull(customOrderRepository, "customOrderRepository cannot be null");
        this.optionCatalog = Objects.requireNonNull(optionCatalog, "optionCatalog cannot be null");
        this.carConfigurator = Objects.requireNonNull(carConfigurator, "carConfigurator cannot be null");
        this.inStockOrderMapper = Objects.requireNonNull(inStockOrderMapper, "inStockOrderMapper cannot be null");
        this.customOrderMapper = Objects.requireNonNull(customOrderMapper, "customOrderMapper cannot be null");
        this.currentUserProvider = Objects.requireNonNull(currentUserProvider, "currentUserProvider cannot be null");
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public InStockOrderResponse createInStockOrder(CreateInStockOrderCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        User customer = accessService.requireUser(currentUserProvider.currentUserId());
        User manager = pickManager();

        CarId carId = new CarId(command.carId());

        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new EntityNotFoundException("Car not found"));

        car.reserve();

        InStockOrder order = new InStockOrder(
                OrderId.generateId(),
                customer.getId(),
                manager.getId(),
                car.getId()
        );

        carRepository.save(car);
        inStockOrderRepository.save(order);

        return inStockOrderMapper.toResponse(order);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public CustomOrderResponse createCustomOrder(CreateCustomOrderCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        User customer = accessService.requireUser(currentUserProvider.currentUserId());
        User manager = pickManager();

        Configuration configuration = customOrderMapper.toConfiguration(command);

        CarModel model = carModelRepository.findById(configuration.modelId())
                .orElseThrow(() -> new EntityNotFoundException("Car model not found"));

        Money totalPrice = carConfigurator.calculateFinalPrice(
                model,
                configuration,
                optionCatalog
        );

        CustomOrder order = new CustomOrder(
                OrderId.generateId(),
                customer.getId(),
                manager.getId(),
                configuration,
                totalPrice
        );

        customOrderRepository.save(order);

        return customOrderMapper.toResponse(order);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public List<InStockOrderResponse> getInStockOrders(GetInStockOrdersQuery query) {
        Objects.requireNonNull(query, "query cannot be null");

        boolean canSeeAll = currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN);
        UserId currentUserId = currentUserProvider.currentUserId();

        return inStockOrderRepository.findAll().stream()
                .filter(order -> canSeeAll || order.getCustomerId().equals(currentUserId))
                .filter(order -> canSeeAll ? (query.customerId() == null || order.getCustomerId().equals(new UserId(query.customerId()))) : true)
                .filter(order -> canSeeAll ? (query.managerId() == null || order.getManagerId().equals(new UserId(query.managerId()))) : true)
                .filter(order -> query.status() == null || order.getStatus() == query.status())
                .map(inStockOrderMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("@orderAccessSecurity.canReadInStockOrder(#orderId.value())")
    public InStockOrderResponse getInStockOrderById(OrderId orderId) {
        Objects.requireNonNull(orderId, "orderId cannot be null");

        InStockOrder order = inStockOrderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("In-stock order not found"));

        return inStockOrderMapper.toResponse(order);
    }

    @Override
    @PreAuthorize("hasAnyRole('USER', 'MANAGER', 'ADMIN')")
    public List<CustomOrderResponse> getCustomOrders(GetCustomOrdersQuery query) {
        Objects.requireNonNull(query, "query cannot be null");

        boolean canSeeAll = currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN);
        UserId currentUserId = currentUserProvider.currentUserId();

        return customOrderRepository.findAll().stream()
                .filter(order -> canSeeAll || order.getCustomerId().equals(currentUserId))
                .filter(order -> canSeeAll ? (query.customerId() == null || order.getCustomerId().equals(new UserId(query.customerId()))) : true)
                .filter(order -> canSeeAll ? (query.managerId() == null || order.getManagerId().equals(new UserId(query.managerId()))) : true)
                .filter(order -> query.status() == null || order.getStatus() == query.status())
                .map(customOrderMapper::toResponse)
                .toList();
    }

    @Override
    @PreAuthorize("@orderAccessSecurity.canReadCustomOrder(#orderId.value())")
    public CustomOrderResponse getCustomOrderById(OrderId orderId) {
        Objects.requireNonNull(orderId, "orderId cannot be null");

        CustomOrder order = customOrderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Custom order not found"));

        return customOrderMapper.toResponse(order);
    }

    @Override
    @PreAuthorize("hasAnyRole('MANAGER', 'ADMIN')")
    public InStockOrderResponse updateInStockOrderStatus(UpdateInStockOrderStatusCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        InStockOrder order = inStockOrderRepository.findById(new OrderId(command.orderId()))
                .orElseThrow(() -> new EntityNotFoundException("In-stock order not found"));

        switch (command.targetStatus()) {
            case APPROVED_BY_MANAGER -> order.approveByManager();
            case WAITING_PAYMENT -> order.markWaitingPayment();
            case PAID -> order.pay();
            case READY_TO_DELIVER -> order.markReadyToDeliver();
            case COMPLETED -> order.complete();
            case CANCELLED -> order.cancel();
            case CREATED -> throw new DomainValidationException("Cannot move order back to CREATED");
        }

        inStockOrderRepository.save(order);
        return inStockOrderMapper.toResponse(order);
    }

    @Override
    @PreAuthorize("hasAnyRole('WAREHOUSE_ADMIN', 'MANAGER', 'ADMIN')")
    public CustomOrderResponse updateCustomOrderStatus(UpdateCustomOrderStatusCommand command) {
        Objects.requireNonNull(command, "command cannot be null");

        CustomOrder order = customOrderRepository.findById(new OrderId(command.orderId()))
                .orElseThrow(() -> new EntityNotFoundException("Custom order not found"));

        switch (command.targetStatus()) {
            case APPROVED_BY_WAREHOUSE -> {
                if (!currentUserProvider.hasAnyRole(Role.WAREHOUSE_ADMIN, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to approve by warehouse");
                }
                order.approveByWarehouse();
            }
            case WAITING_PAYMENT -> {
                if (!currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to change order status");
                }
                order.markWaitingPayment();
            }
            case PAID -> {
                if (!currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to change order status");
                }
                order.pay();
            }
            case WAITING_DELIVERY -> {
                if (!currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to change order status");
                }
                order.markWaitingDelivery();
            }
            case READY_TO_DELIVER -> {
                if (!currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to change order status");
                }
                order.markReadyToDeliver();
            }
            case COMPLETED -> {
                if (!currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to change order status");
                }
                order.complete();
            }
            case CANCELLED -> {
                if (!currentUserProvider.hasAnyRole(Role.MANAGER, Role.ADMIN)) {
                    throw new DomainValidationException("User is not allowed to change order status");
                }
                order.cancel();
            }
            case CREATED -> throw new DomainValidationException("Cannot move order back to CREATED");
        }

        customOrderRepository.save(order);
        return customOrderMapper.toResponse(order);
    }

    @Override
    @PreAuthorize("@orderAccessSecurity.canReadInStockOrder(#orderId.value())")
    public void deleteInStockOrder(OrderId orderId) {
        Objects.requireNonNull(orderId, "orderId cannot be null");

        InStockOrder order = inStockOrderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("In-stock order not found"));
        ensureCanCancelOrder(order.getCustomerId());
        order.cancel();
        inStockOrderRepository.save(order);
    }

    @Override
    @PreAuthorize("@orderAccessSecurity.canReadCustomOrder(#orderId.value())")
    public void deleteCustomOrder(OrderId orderId) {
        Objects.requireNonNull(orderId, "orderId cannot be null");

        CustomOrder order = customOrderRepository.findById(orderId)
                .orElseThrow(() -> new EntityNotFoundException("Custom order not found"));
        ensureCanCancelOrder(order.getCustomerId());
        order.cancel();
        customOrderRepository.save(order);
    }

    private void ensureCanCancelOrder(UserId customerId) {
        if (currentUserProvider.hasAnyRole(Role.ADMIN, Role.MANAGER)) {
            return;
        }

        UserId currentUserId = currentUserProvider.currentUserId();
        if (currentUserProvider.hasRole(Role.USER) && currentUserId.equals(customerId)) {
            return;
        }

        throw new DomainValidationException("User is not allowed to cancel this order");
    }

    private User pickManager() {
        List<User> managers = userRepository.findByRole(Role.MANAGER);

        return managers.stream()
                .findAny()
                .orElseThrow(() -> new DomainValidationException("No managers available"));
    }
}
