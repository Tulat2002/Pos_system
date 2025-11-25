package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.Store;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryDto {

    private Long id;

    private String name;
//
//    private Store store;

    private Long storeId;

}
