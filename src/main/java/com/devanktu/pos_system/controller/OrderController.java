package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.domain.enums.OrderStatus;
import com.devanktu.pos_system.domain.enums.PaymentType;
import com.devanktu.pos_system.payload.dto.OrderDto;
import com.devanktu.pos_system.service.OrderService;
import com.devanktu.pos_system.util.exception.UserException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/orders")
    public ResponseEntity<OrderDto> createOrder(@RequestBody OrderDto orderDto) throws UserException {
        return ResponseEntity.ok(this.orderService.createOrder(orderDto));
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<OrderDto> getOrderById(@PathVariable Long id) throws Exception {
        return ResponseEntity.ok(this.orderService.getOrderById(id));
    }

    @GetMapping("/orders/branch/{branchId}")
    public ResponseEntity<List<OrderDto>> getOrdersByBranch(@PathVariable Long branchId,
                                                            @RequestParam(required = false) Long customerId,
                                                            @RequestParam(required = false) Long cashierId,
                                                            @RequestParam(required = false) PaymentType paymentType,
                                                            @RequestParam(required = false) OrderStatus orderStatus) throws Exception {
        return ResponseEntity.ok(this.orderService
                .getOrdersByBranch(branchId, customerId, cashierId, paymentType, orderStatus));
    }

    @GetMapping("/orders/cashier/{id}")
    public ResponseEntity<List<OrderDto>> getOrderByCashier(@PathVariable Long id)  {
        return ResponseEntity.ok(this.orderService.getOrderByCashier(id));
    }

    @GetMapping("/orders/today/branch/{id}")
    public ResponseEntity<List<OrderDto>> getTodayOrder(@PathVariable Long id)  {
        return ResponseEntity.ok(this.orderService.getTodayOrdersByBranch(id));
    }

    @GetMapping("/orders/customer/{id}")
    public ResponseEntity<List<OrderDto>> getCustomerOrder(@PathVariable Long id)  {
        return ResponseEntity.ok(this.orderService.getOrdersByCustomerId(id));
    }

    @GetMapping("/orders/recent/{branchId}")
    public ResponseEntity<List<OrderDto>> getRecentOrder(@PathVariable Long branchId)  {
        return ResponseEntity.ok(this.orderService.getTop5RecentOrdersByBranchId(branchId));
    }

}
