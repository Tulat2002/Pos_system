package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.StoreContact;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.domain.enums.StoreStatus;
import jakarta.persistence.Column;
import jakarta.persistence.OneToOne;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;

@Data
public class StoreDto {

    private Long id;

    private String brand;

    private UserDto storeAdmin;

    private String description;

    private String storeType;

    private StoreStatus status;

    private StoreContact contact;

    private Instant createdAt;

    private Instant updatedAt;

}
