package com.devanktu.pos_system.payload.dto;

import com.devanktu.pos_system.domain.enums.UserRole;
import lombok.Data;

import java.time.Instant;

@Data
public class UserDto {

    private Long id;
    private String fullName;
    private String email;
    private String phone;
    private UserRole role;
    private String password;

    private Long branchId;
    private Long storeId;

    private Instant createdAt;
    private Instant updatedAt;
    private Instant lastLogin;
    private String createdBy;
    private String updatedBy;

}
