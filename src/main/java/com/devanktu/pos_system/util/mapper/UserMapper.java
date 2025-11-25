package com.devanktu.pos_system.util.mapper;

import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.payload.dto.UserDto;

public class UserMapper {

    public static UserDto toDTO(User savedUser) {
        UserDto userDto = new UserDto();
        userDto.setId(savedUser.getId());
        userDto.setFullName(savedUser.getFullName());
        userDto.setEmail(savedUser.getEmail());
        userDto.setRole(savedUser.getRole());
        userDto.setPhone(savedUser.getPhone());
        userDto.setCreatedAt(savedUser.getCreatedAt());
        userDto.setUpdatedAt(savedUser.getUpdatedAt());
        userDto.setLastLogin(savedUser.getLastLogin());
        userDto.setStoreId(savedUser.getStore() != null ? savedUser.getStore().getId() : null);
        userDto.setBranchId(savedUser.getBranch() != null ? savedUser.getBranch().getId() : null);
        return userDto;
    }

    public static User toEntity(UserDto userDto) {
        User createUser = new User();
        //createUser.setId(userDto.getId());
        createUser.setFullName(userDto.getFullName());
        createUser.setEmail(userDto.getEmail());
        createUser.setRole(userDto.getRole());
        createUser.setPhone(userDto.getPhone());
        createUser.setPassword(userDto.getPassword());
        createUser.setCreatedAt(userDto.getCreatedAt());
        createUser.setUpdatedAt(userDto.getUpdatedAt());
        createUser.setLastLogin(userDto.getLastLogin());
        return createUser;
    }

}
