package com.devanktu.pos_system.service.impl;

import com.devanktu.pos_system.config.JwtProvider;
import com.devanktu.pos_system.domain.User;
import com.devanktu.pos_system.repository.UserRepository;
import com.devanktu.pos_system.service.UserService;
import com.devanktu.pos_system.util.exception.UserException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;

    public UserServiceImpl(UserRepository userRepository, JwtProvider jwtProvider) {
        this.userRepository = userRepository;
        this.jwtProvider = jwtProvider;
    }

    @Override
    public User getUserFromJwtToken(String token) throws UserException {
        String email = this.jwtProvider.getEmailFromToken(token);
        User user = this.userRepository.findByEmail(email);
        if (user == null){
            throw new UserException("Invalid token");
        }
        return user;
    }

    @Override
    public User getCurrentUser() throws UserException {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = this.userRepository.findByEmail(email);
        if (user == null){
            throw new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getUserByEmail(String email) throws UserException {
        User user = this.userRepository.findByEmail(email);
        if (user == null){
            throw new UserException("User not found");
        }
        return user;
    }

//    @Override
//    public User getUserById(Long id) {
//        Optional<User> user = this.userRepository.findById(id);
//        if (user.isPresent()){
//            return user.get();
//        }
//        return null;
//    }
    @Override
    public User getUserById(Long id) throws UserException {
        return this.userRepository.findById(id).orElseThrow(() -> new UserException("User not found"));
    }

    @Override
    public List<User> getAllUser() {
        return this.userRepository.findAll();
    }
}
