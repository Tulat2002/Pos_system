package com.devanktu.pos_system.payload.dto;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
public class InventoryDto {

    private Long id;

    private BranchDto branch;

    private Long branchId;
    private Long productId;

    private ProductDto product;

    private Integer quantity;

    private Instant lastUpdate;

}
