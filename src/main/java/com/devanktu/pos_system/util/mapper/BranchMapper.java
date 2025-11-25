package com.devanktu.pos_system.util.mapper;

import com.devanktu.pos_system.domain.Branch;
import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.payload.dto.BranchDto;

import java.time.Instant;

public class BranchMapper {

    public static BranchDto toDTO(Branch branch) {
        return BranchDto.builder()
                .id(branch.getId())
                .name(branch.getName())
                .address(branch.getAddress())
                .phone(branch.getPhone())
                .email(branch.getEmail())
                .closeTime(branch.getCloseTime())
                .openTime(branch.getOpenTime())
                .workingDays(branch.getWorkingDays())
                .storeId(branch.getStore() != null ? branch.getStore().getId() : null)
                .createdAt(branch.getCreatedAt())
                .updatedAt(branch.getUpdatedAt())
                .build();
    }

    public static Branch toEntity(BranchDto branchDto, Store store) {
        return Branch.builder()
                .name(branchDto.getName())
                .address(branchDto.getAddress())
                .store(store)
                .email(branchDto.getEmail())
                .phone(branchDto.getPhone())
                .closeTime(branchDto.getCloseTime())
                .openTime(branchDto.getOpenTime())
                .workingDays(branchDto.getWorkingDays())
                .createdAt(Instant.now())
                .updatedAt(Instant.now())
                .build();
    }

}
