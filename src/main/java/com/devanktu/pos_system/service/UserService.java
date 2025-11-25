package com.devanktu.pos_system.service;

import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.util.exception.UserException;

import java.util.List;

public interface UserService {

    User getUserFromJwtToken(String token) throws UserException;
    User getCurrentUser() throws UserException;
    User getUserByEmail(String email) throws UserException;
    User getUserById(Long id) throws UserException;
    List<User> getAllUser();

}
