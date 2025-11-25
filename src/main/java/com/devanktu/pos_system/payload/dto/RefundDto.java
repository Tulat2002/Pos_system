package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.enums.PaymentType;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class RefundDto {

    private Long id;

    private OrderDto order;
    private Long orderId;

    private String reason;

    private Double amount;

    private Long shiftReportId;

    private UserDto cashier;
    private String cashierName;

    private BranchDto branch;
    private Long branchId;

    private PaymentType paymentType;

    private Instant createdAt;
}
