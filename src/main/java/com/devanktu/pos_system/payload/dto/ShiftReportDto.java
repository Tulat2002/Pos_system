package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.*;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class ShiftReportDto {

    private Long id;

    private Instant shiftStart;
    private Instant shiftEnd;

    private Double totalSales;
    private Double totalRefunds;
    private Double netSale;
    private int totalOrders;

    private UserDto cashier;
    private Long cashierId;
    private Long branchId;

    private BranchDto branch;

    private List<PaymentSummary> paymentSummaries;

    private List<ProductDto> totalSellingProducts;

    private List<OrderDto> recentOrders;

    private List<RefundDto> refunds;

}
