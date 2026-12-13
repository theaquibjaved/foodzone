package com.aquib.food_zone.service;

import com.aquib.food_zone.dto.request.UserRequest;
import com.aquib.food_zone.dto.response.UserResponse;
import com.aquib.food_zone.entity.User;
import com.aquib.food_zone.enums.Role;
import com.aquib.food_zone.exception.ConflictException;
import com.aquib.food_zone.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse registerUser(UserRequest request){

        log.info("User registration started");

        if(userRepository.existsByEmail(request.getEmail())){
            log.warn("Registration rejected: email already exists");
            throw new ConflictException("Email is already registered");
        }
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);
        user.setRole(Role.DONOR);

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with ID: {}", savedUser.getId());

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());

        return response;
    }
}
