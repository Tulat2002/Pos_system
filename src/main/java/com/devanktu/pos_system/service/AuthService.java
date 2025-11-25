package com.devanktu.pos_system.service;

import com.devanktu.pos_system.payload.dto.UserDto;
import com.devanktu.pos_system.payload.response.AuthResponse;
import com.devanktu.pos_system.util.exception.UserException;

public interface AuthService {

    AuthResponse signup(UserDto userDto) throws UserException;

    AuthResponse login(UserDto userDto) throws UserException;

}
