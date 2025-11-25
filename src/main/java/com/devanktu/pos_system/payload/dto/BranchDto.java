package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.Store;
import com.devanktu.pos_system.domain.User;
import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

@Data
@Builder
public class BranchDto {

    private Long id;

    private String name;

    private String address;

    private String phone;

    private String email;

    private List<String> workingDays;

    private Instant openTime;

    private Instant closeTime;

    private StoreDto store;

    private Long storeId;

    private UserDto manager;

    private Instant createdAt;
    private Instant updatedAt;

}
