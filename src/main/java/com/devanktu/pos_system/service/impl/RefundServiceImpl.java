package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.domain.Branch;
import com.devanktu.pos_system.domain.Order;
import com.devanktu.pos_system.domain.Refund;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.payload.dto.RefundDto;
import com.devanktu.pos_system.repository.OrderRepository;
import com.devanktu.pos_system.repository.RefundRepository;
import com.devanktu.pos_system.service.RefundService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.RefundMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RefundServiceImpl implements RefundService {

    private final RefundRepository refundRepository;
    private final UserService userService;
    private final OrderRepository orderRepository;

    public RefundServiceImpl(RefundRepository refundRepository, UserService userService, OrderRepository orderRepository) {
        this.refundRepository = refundRepository;
        this.userService = userService;
        this.orderRepository = orderRepository;
    }

    @Override
    public RefundDto createRefund(RefundDto refund) throws Exception {
        User cashier = this.userService.getCurrentUser();
        Order order = this.orderRepository.findById(refund.getOrderId())
                .orElseThrow(() -> new Exception("Order not found"));
        Branch branch = order.getBranch();
        Refund createRefund = Refund.builder()
                .order(order)
                .cashier(cashier)
                .branch(branch)
                .reason(refund.getReason())
                .amount(refund.getAmount())
                .createdAt(refund.getCreatedAt())
                .build();
        Refund createdRefund = this.refundRepository.save(createRefund);
        return RefundMapper.toDto(createdRefund);
    }

    @Override
    public List<RefundDto> getAllRefunds() {
        return this.refundRepository.findAll().stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByCashier(Long cashierId) {
        return this.refundRepository.findByCashierId(cashierId)
                .stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByShiftReport(Long shiftReportId) {
        return this.refundRepository.findByShiftReportId(shiftReportId)
                .stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByCashierAndDateRange(Long cashierId, Instant startDate, Instant endDate) {
        return this.refundRepository.findByCashierIdAndCreatedAtBetween(cashierId, startDate, endDate)
                .stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDto> getRefundByBranch(Long branchId) {
        return this.refundRepository.findByBranchId(branchId)
                .stream().map(RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public RefundDto getRefundById(Long refundId) throws Exception {
        return this.refundRepository.findById(refundId)
                .map(RefundMapper::toDto).orElseThrow(() -> new Exception("Refund not found."));
    }

    @Override
    public void deleteRefund(Long refundId) throws Exception {
        this.getRefundById(refundId);
        this.refundRepository.deleteById(refundId);
    }
}
