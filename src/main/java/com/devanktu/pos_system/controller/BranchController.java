package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.payload.dto.BranchDto;
import com.devanktu.pos_system.payload.response.ApiResponse;
import com.devanktu.pos_system.service.BranchService;
import com.devanktu.pos_system.util.exception.UserException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class BranchController {

    private final BranchService branchService;

    public BranchController(BranchService branchService) {
        this.branchService = branchService;
    }

    @PostMapping("/branchs")
    public ResponseEntity<BranchDto> createBranch(@RequestBody BranchDto branchDto) throws UserException {
        BranchDto createdBranch = this.branchService.createBranch(branchDto);
        return ResponseEntity.ok(createdBranch);
    }

    @GetMapping("/branchs/{id}")
    public ResponseEntity<BranchDto> getBranchById(@PathVariable Long id) throws Exception {
        BranchDto branchDto = this.branchService.getBranchById(id);
        return ResponseEntity.ok(branchDto);
    }

    @GetMapping("/branchs/store/{storeId}")
    public ResponseEntity<List<BranchDto>> getAllBranchesByStoreId(@PathVariable Long storeId) throws Exception {
        List<BranchDto> branchDtos = this.branchService.getAllBranchesByStoreId(storeId);
        return ResponseEntity.ok(branchDtos);
    }

    @PutMapping("/branchs/{id}")
    public ResponseEntity<BranchDto> updateBranch(@PathVariable Long id, @RequestBody BranchDto branchDto) throws Exception {
        BranchDto updatedBranch = this.branchService.updateBranch(id, branchDto);
        return ResponseEntity.ok(updatedBranch);
    }

    @DeleteMapping("/branchs/{id}")
    public ResponseEntity<ApiResponse> deleteBranchById(@PathVariable Long id) throws Exception {
        this.branchService.deleteBranch(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Branch deleted successfully");
        return ResponseEntity.ok(apiResponse);
    }

}
