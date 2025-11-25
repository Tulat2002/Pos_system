package com.devanktu.pos_system.util.mapper;

import com.devanktu.pos_system.domain.Order;
import com.devanktu.pos_system.domain.Product;
import com.devanktu.pos_system.domain.Refund;
import com.devanktu.pos_system.domain.ShiftReport;
import com.devanktu.pos_system.payload.dto.OrderDto;
import com.devanktu.pos_system.payload.dto.ProductDto;
import com.devanktu.pos_system.payload.dto.RefundDto;
import com.devanktu.pos_system.payload.dto.ShiftReportDto;

import java.util.List;
import java.util.stream.Collectors;

public class ShiftReportMapper {

    public static ShiftReportDto toDto(ShiftReport entity) {
        return ShiftReportDto.builder()
                .id(entity.getId())
                .shiftEnd(entity.getShiftEnd())
                .shiftStart(entity.getShiftStart())
                .totalSales(entity.getTotalSales())
                //.totalOrders(entity.getTotalRefunds())
                .netSale(entity.getNetSale())
                .totalOrders(entity.getTotalOrders())
                .cashier(UserMapper.toDTO(entity.getCashier()))
                .cashierId(entity.getCashier().getId())
                .branchId(entity.getBranch().getId())
                .recentOrders(mapOrder(entity.getRecentOrders()))
                .totalSellingProducts(mapProducts(entity.getTotalSellingProducts()))
                .refunds(mapRefunds(entity.getRefunds()))
                .paymentSummaries(entity.getPaymentSummaries())
                .build();
    }

    private static List<RefundDto> mapRefunds(List<Refund> refunds) {
        if (refunds == null || refunds.isEmpty()) {return null;}
        return refunds.stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    private static List<ProductDto> mapProducts(List<Product> topSellingProducts){
        if(topSellingProducts == null || topSellingProducts.isEmpty()){return null;}
        return topSellingProducts.stream().map(ProductMapper::toDTO).collect(Collectors.toList());
    }

    private static List<OrderDto> mapOrder(List<Order> recentOrders) {
        if (recentOrders == null || recentOrders.isEmpty()) {return null;}
        return recentOrders.stream().map(OrderMapper::toDto).collect(Collectors.toList());
    }

}
