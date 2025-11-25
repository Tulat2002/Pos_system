package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.Branch;
import com.devanktu.pos_system.domain.Customer;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.PaymentType;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class OrderDto {

    private Long id;

    private Double totalAmount;

    private Instant createdAt;

    private Long branchId;
    private Long customerId;

    private BranchDto branch;

    private UserDto cashier;

    private Customer customer;

    private List<OrderItemDto> items;

    private PaymentType paymentType;

}
