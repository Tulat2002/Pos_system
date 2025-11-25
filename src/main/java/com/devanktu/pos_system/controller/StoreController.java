package com.devanktu.pos_system.controller;

import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.StoreStatus;
import com.devanktu.pos_system.payload.dto.StoreDto;
import com.devanktu.pos_system.payload.response.ApiResponse;
import com.devanktu.pos_system.service.StoreService;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import com.devanktu.pos_system.util.mapper.StoreMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class StoreController {

    private final StoreService storeService;
    private final UserService userService;

    public StoreController(StoreService storeService, UserService userService) {
        this.storeService = storeService;
        this.userService = userService;
    }

    @PostMapping("/stores")
    public ResponseEntity<StoreDto> createStore(@RequestBody StoreDto storeDto, @RequestHeader("Authorization") String jwt) throws UserException {
        User user = this.userService.getUserFromJwtToken(jwt);
        return ResponseEntity.ok(this.storeService.createStore(storeDto, user));
    }

    @GetMapping("/stores/{id}")
    public ResponseEntity<StoreDto> getStoreById(@PathVariable Long id, @RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(this.storeService.getStoreById(id));
    }

    @GetMapping("/stores")
    public ResponseEntity<List<StoreDto>> getAllStores(
            @RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(this.storeService.getAllStore());
    }

    @GetMapping("/stores/admin")
    public ResponseEntity<StoreDto> getStoreByAdmin(@RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(StoreMapper.toDTO(this.storeService.getStoreByAdmin()));
    }

    @GetMapping("/stores/employee")
    public ResponseEntity<StoreDto> getStoreByEmployee(@RequestHeader("Authorization") String jwt) throws Exception {
        return ResponseEntity.ok(this.storeService.getStoreByEmployee());
    }

    @PutMapping("/stores/{id}")
    public ResponseEntity<StoreDto> updateStore(@PathVariable Long id, @RequestBody StoreDto storeDto) throws Exception {
        return ResponseEntity.ok(this.storeService.updateStore(id, storeDto));
    }

    @PutMapping("/stores/{id}/moderate")
    public ResponseEntity<StoreDto> moderateStore(@PathVariable Long id, @RequestParam StoreStatus status) throws Exception {
        return ResponseEntity.ok(this.storeService.moderateStore(id, status));
    }

    @DeleteMapping("/stores/{id}")
    public ResponseEntity<ApiResponse> deleteStore(@PathVariable Long id) throws Exception {
        storeService.deleteStore(id);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Deleted store successfully");
        return ResponseEntity.ok(apiResponse);
    }

}
