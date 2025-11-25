package com.devanktu.pos_system.service;

import com.devanktu.pos_system.domain.Refund;
import com.devanktu.pos_system.payload.dto.RefundDto;
import com.devanktu.pos_system.util.exception.UserException;

import java.time.Instant;
import java.util.List;

public interface RefundService {

    RefundDto createRefund(RefundDto refund) throws Exception;
    List<RefundDto> getAllRefunds();
    List<RefundDto> getRefundByCashier(Long cashierId);
    List<RefundDto> getRefundByShiftReport(Long shiftReportId);
    List<RefundDto> getRefundByCashierAndDateRange(Long cashierId, Instant startDate, Instant endDate);
    List<RefundDto> getRefundByBranch(Long branchId);
    RefundDto getRefundById(Long refundId) throws Exception;
    void deleteRefund(Long refundId) throws Exception;

}
