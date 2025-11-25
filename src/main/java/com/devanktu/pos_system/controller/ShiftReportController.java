package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.payload.dto.ShiftReportDto;
import com.devanktu.pos_system.service.ShiftReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/v1/shift-reports")
public class ShiftReportController {

    private final ShiftReportService shiftReportService;

    public ShiftReportController(ShiftReportService shiftReportService) {
        this.shiftReportService = shiftReportService;
    }

    @PostMapping("/start")
    public ResponseEntity<?> startShift(
            @RequestParam Long cashierId,
            @RequestParam Long branchId
    ) {
        try {
            ShiftReportDto dto = shiftReportService.startShift(cashierId, branchId, null);
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/end")
    public ResponseEntity<?> endShift(@RequestParam Long shiftReportId) {
        try {
            ShiftReportDto dto = shiftReportService.endShift(shiftReportId, Instant.now());
            return ResponseEntity.ok(dto);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getShiftById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(shiftReportService.getShiftReportById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<?> getShiftReportsByBranch(@PathVariable Long branchId) {
        return ResponseEntity.ok(shiftReportService.getShiftReportsByBranchId(branchId));
    }

    @GetMapping("/cashier/{cashierId}")
    public ResponseEntity<?> getShiftReportsByCashier(@PathVariable Long cashierId) {
        return ResponseEntity.ok(shiftReportService.getShiftReportsByCashierId(cashierId));
    }

    @GetMapping("/current")
    public ResponseEntity<?> getCurrentShiftProgress(@RequestParam Long cashierId) {
        try {
            return ResponseEntity.ok(shiftReportService.getCurrentShiftProgress(cashierId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/cashier/{cashierId}/date")
    public ResponseEntity<?> getShiftByDate(
            @PathVariable Long cashierId,
            @RequestParam String date
    ) {
        try {
            Instant parsed = Instant.parse(date);
            ShiftReportDto result = shiftReportService.getShiftByCashierAndDate(cashierId, parsed);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
