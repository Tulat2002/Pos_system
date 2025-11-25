package com.devanktu.pos_system.service;

import com.devanktu.pos_system.domain.enums.OrderStatus;
import com.devanktu.pos_system.domain.enums.PaymentType;
import com.devanktu.pos_system.payload.dto.OrderDto;
import com.devanktu.pos_system.util.exception.UserException;

import java.util.List;

public interface OrderService {

    OrderDto createOrder(OrderDto orderDto) throws UserException;
    OrderDto getOrderById(Long id) throws Exception;
    List<OrderDto> getOrdersByBranch(Long branchId, Long customerId, Long cashierId,
                                     PaymentType paymentType, OrderStatus orderStatus);
    List<OrderDto> getOrderByCashier(Long cashierId);
    void deleteOrder(Long id) throws Exception;
    List<OrderDto> getTodayOrdersByBranch(Long branchId);
    List<OrderDto> getOrdersByCustomerId(Long customerId);
    List<OrderDto> getTop5RecentOrdersByBranchId(Long branchId);

}
