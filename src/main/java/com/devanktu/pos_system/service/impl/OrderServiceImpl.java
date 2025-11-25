package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.*;
import com.devanktu.pos_system.domain.enums.OrderStatus;
import com.devanktu.pos_system.domain.enums.PaymentType;
import com.devanktu.pos_system.payload.dto.OrderDto;
import com.devanktu.pos_system.repository.OrderItemRepository;
import com.devanktu.pos_system.repository.OrderRepository;
import com.devanktu.pos_system.repository.ProductRepository;
import com.devanktu.pos_system.service.OrderService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.OrderMapper;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    private final UserService userService;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderServiceImpl(UserService userService, OrderRepository orderRepository, ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.userService = userService;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public OrderDto createOrder(OrderDto orderDto) throws UserException {
        User cashier = this.userService.getCurrentUser();
        Branch branch = cashier.getBranch();
        if (branch == null) {
            throw new UserException("Branch not found");
        }
        Order order = Order.builder()
                .branch(branch)
                .cashier(cashier)
                .customer(orderDto.getCustomer())
                .paymentType(orderDto.getPaymentType())
                .build();

        List<OrderItem> orderItems = orderDto.getItems().stream().map(
                iTemDto -> {
                                Product product = this.productRepository.findById(iTemDto.getProductId())
                                        .orElseThrow(() -> new EntityNotFoundException("Product not found"));

                                return OrderItem.builder()
                                        .product(product)
                                        .quantity(iTemDto.getQuantity())
                                        .price(product.getSellingPrice() * iTemDto.getQuantity())
                                        .order(order)
                                        .build();
                                }
        ).toList();

        double total = orderItems.stream().mapToDouble(OrderItem::getPrice).sum();
        order.setTotalAmount(total);
        order.setItems(orderItems);
        Order savedOrder = this.orderRepository.save(order);

        return OrderMapper.toDto(savedOrder);
    }

    @Override
    public OrderDto getOrderById(Long id) throws Exception {
        return this.orderRepository.findById(id).map(OrderMapper::toDto)
                .orElseThrow(() -> new Exception("Order not found with id " + id));
    }

    @Override
    public List<OrderDto> getOrdersByBranch(Long branchId, Long customerId, Long cashierId,
                                            PaymentType paymentType, OrderStatus orderStatus) {
        return this.orderRepository.findByBranchId(branchId).stream()

                .filter(order -> customerId == null || (order.getCustomer() != null &&
                        order.getCustomer().getId().equals(customerId)))

                .filter(order -> cashierId == null || order.getCashier() != null &&
                        order.getCashier().getId().equals(cashierId))

                .filter(order -> paymentType == null || order.getPaymentType() == paymentType)

                .map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrderByCashier(Long cashierId) {
        return this.orderRepository.findByCashierId(cashierId)
                .stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void deleteOrder(Long id) throws Exception {
        Order order = this.orderRepository.findById(id)
                .orElseThrow(() -> new Exception("Order not found with id " + id));
        this.orderRepository.delete(order);
    }

//    @Override
//    public List<OrderDto> getTodayOrdersByBranch(Long branchId) {
//        Instant today = Instant.now();
//        Instant start = today.atStartOfDay();
//        Instant end = today.plusDays(1).atStartOfDay();
//        return this.orderRepository.findByBranchIdAndCreatedAtBetween(branchId, start, end)
//                .stream().map(OrderMapper::toDto).collect(Collectors.toList());
//    }
    @Override
    public List<OrderDto> getTodayOrdersByBranch(Long branchId) {
        ZoneId zone = ZoneId.systemDefault(); // hoặc ZoneId.of("Asia/Bangkok") nếu bạn muốn cố định
        LocalDate today = LocalDate.now(zone);

        Instant start = today.atStartOfDay(zone).toInstant();
        Instant end = today.plusDays(1).atStartOfDay(zone).toInstant();

        return this.orderRepository
                .findByBranchIdAndCreatedAtBetween(branchId, start, end)
                .stream()
                .map(OrderMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getOrdersByCustomerId(Long customerId) {
        return this.orderRepository.findByCustomerId(customerId)
                .stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<OrderDto> getTop5RecentOrdersByBranchId(Long branchId) {
        return this.orderRepository.findTop5ByBranchIdOrderByCreatedAtDesc(branchId)
                .stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }
}
