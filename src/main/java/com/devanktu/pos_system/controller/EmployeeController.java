package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.UserRole;
import com.devanktu.pos_system.payload.dto.UserDto;
import com.devanktu.pos_system.payload.response.ApiResponse;
import com.devanktu.pos_system.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping("/employees/store/{storeId}")
    public ResponseEntity<UserDto> createStoreEmployee(@PathVariable Long storeId,
                                                       @RequestBody UserDto userDto) throws Exception {
        UserDto employee = this.employeeService.createStoreEmployee(userDto, storeId);
        return ResponseEntity.ok(employee);
    }

    @PostMapping("/employees/branch/{branchId}")
    public ResponseEntity<UserDto> createBranchEmployee(@PathVariable Long branchId,
                                                        @RequestBody UserDto userDto) throws Exception {
        UserDto employee = this.employeeService.createBranchEmployee(userDto, branchId);
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/employees/{id}")
    public ResponseEntity<User> updateEmployee(@PathVariable Long id,
                                               @RequestBody UserDto userDto) throws Exception {
        User employee = this.employeeService.updateEmployee(id, userDto);
        return ResponseEntity.ok(employee);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<ApiResponse> deleteEmployee(@PathVariable Long id) throws Exception {
        this.employeeService.deleteEmployee(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Employee deleted successfully");
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/employees/store/{id}")
    public ResponseEntity<List<UserDto>> getStoreEmployee(@PathVariable Long id,
                                                       @RequestParam(required = false) UserRole userRole) throws Exception {
        List<UserDto> employee = this.employeeService.findStoreEmployees(id, userRole);
        return ResponseEntity.ok(employee);
    }

    @GetMapping("/employees/branch/{id}")
    public ResponseEntity<List<UserDto>> getBranchEmployee(@PathVariable Long id,
                                                       @RequestParam(required = false) UserRole userRole) throws Exception {
        List<UserDto> employee = this.employeeService.findBranchEmployees(id, userRole);
        return ResponseEntity.ok(employee);
    }

}
