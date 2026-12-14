package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.LoginRequest;
import com.aquib.food_zone.dto.request.UserRequest;
import com.aquib.food_zone.dto.response.LoginResponse;
import com.aquib.food_zone.dto.response.UserResponse;
import com.aquib.food_zone.entity.User;
import com.aquib.food_zone.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRequest userRequest){
        UserResponse createdUser = userService.registerUser(userRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdUser);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse response = userService.login(loginRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
