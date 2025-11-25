package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.payload.dto.RefundDto;
import com.devanktu.pos_system.service.RefundService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class RefundController {

    private final RefundService refundService;

    public RefundController(RefundService refundService) {
        this.refundService = refundService;
    }

    @PostMapping("/refunds")
    public ResponseEntity<RefundDto> createRefund(@RequestBody RefundDto refundDto) throws Exception {
        RefundDto refund = this.refundService.createRefund(refundDto);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/refunds")
    public ResponseEntity<List<RefundDto>> getAllRefunds() throws Exception {
        List<RefundDto> refunds = this.refundService.getAllRefunds();
        return ResponseEntity.ok(refunds);
    }

    @GetMapping("/refunds/cashier/{cashierId}")
    public ResponseEntity<List<RefundDto>> getRefundByCashier(@PathVariable Long cashierId) throws Exception {
        List<RefundDto> refundDtos = this.refundService.getRefundByCashier(cashierId);
        return ResponseEntity.ok(refundDtos);
    }

    @GetMapping("/refunds/branch/{branchId}")
    public ResponseEntity<List<RefundDto>> getRefundByBranch(@PathVariable Long branchId) throws Exception {
        List<RefundDto> refund = this.refundService.getRefundByBranch(branchId);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/refunds/shift/{shiftId}")
    public ResponseEntity<List<RefundDto>> getRefundByShift(@PathVariable Long shiftId) throws Exception {
        List<RefundDto> refund = this.refundService.getRefundByShiftReport(shiftId);
        return ResponseEntity.ok(refund);
    }

    @GetMapping("/refunds/cashier/{cashierId}/range")
    public ResponseEntity<List<RefundDto>> getRefundByCashierAndDateRange(@PathVariable Long cashierId,
                                                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant startDate,
                                                                          @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant endDate) throws Exception {
        List<RefundDto> refundDtos = this.refundService.getRefundByCashierAndDateRange(cashierId, startDate, endDate);
        return ResponseEntity.ok(refundDtos);
    }

    @GetMapping("/refunds/{id}")
    public ResponseEntity<RefundDto> getRefundById(@PathVariable Long id) throws Exception {
        RefundDto refund = this.refundService.getRefundById(id);
        return ResponseEntity.ok(refund);
    }

}
