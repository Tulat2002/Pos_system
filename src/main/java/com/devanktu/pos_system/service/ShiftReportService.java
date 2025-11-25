package com.devanktu.pos_system.service;

import com.devanktu.pos_system.payload.dto.ShiftReportDto;
import com.devanktu.pos_system.util.exception.UserException;

import java.time.Instant;
import java.util.List;

public interface ShiftReportService {

    ShiftReportDto startShift(Long cashierId, Long branchId, Instant shiftStart) throws Exception;

    ShiftReportDto endShift(Long shiftReportId, Instant shiftEnd) throws Exception;

    ShiftReportDto getShiftReportById(Long id) throws Exception;

    List<ShiftReportDto> getAllShiftReports();

    List<ShiftReportDto> getShiftReportsByBranchId(Long branchId);

    List<ShiftReportDto> getShiftReportsByCashierId(Long cashierId);

    ShiftReportDto getCurrentShiftProgress(Long cashierId) throws Exception;

    ShiftReportDto getShiftByCashierAndDate(Long cashierId, Instant date) throws Exception;

}
