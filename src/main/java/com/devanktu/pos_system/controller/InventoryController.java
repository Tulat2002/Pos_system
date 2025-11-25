package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.payload.dto.InventoryDto;
import com.devanktu.pos_system.payload.response.ApiResponse;
import com.devanktu.pos_system.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @PostMapping("/inventories")
    public ResponseEntity<InventoryDto> createInventory(@RequestBody InventoryDto inventoryDto) throws Exception {
        return ResponseEntity.ok(this.inventoryService.createInventory(inventoryDto));
    }

    @PutMapping("/inventories/{id}")
    public ResponseEntity<InventoryDto> updateInventory(@RequestBody InventoryDto inventoryDto,
                                                        @PathVariable("id") Long id) throws Exception {
        return ResponseEntity.ok(this.inventoryService.updateInventory(id, inventoryDto));
    }

    @DeleteMapping("/inventories/{id}")
    public ResponseEntity<ApiResponse> deleteInventory(@PathVariable("id") Long id) throws Exception {
        this.inventoryService.deleteInventory(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Inventory deleted successfully");
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/inventories/branch/{branchId}/product/{productId}")
    public ResponseEntity<InventoryDto> getInventoryByProductAndBranchId(@PathVariable Long branchId,
                                                                         @PathVariable Long productId) throws Exception {
        return ResponseEntity.ok(this.inventoryService.getInventoryByProductIdAndBranchId(productId, branchId));
    }

    @GetMapping("/inventories/branch/{branchId}")
    public ResponseEntity<List<InventoryDto>> getInventoryByBranch(@PathVariable Long branchId) {
        return ResponseEntity.ok(this.inventoryService.getAllInventoryByBranchId(branchId));
    }

}
