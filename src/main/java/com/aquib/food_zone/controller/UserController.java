package com.aquib.food_zone.controller;

import com.aquib.food_zone.dto.request.LoginRequest;
import com.aquib.food_zone.dto.request.UserRequest;
import com.aquib.food_zone.dto.response.LoginResponse;
import com.aquib.food_zone.dto.response.UserResponse;
import com.aquib.food_zone.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "APIs for user registration and authentication")
public class UserController {
    private final UserService userService;

    @Operation(summary = "Register a user",
            description = "Creates a new user account and associated donor profile.")
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRequest userRequest){
        UserResponse createdUser = userService.registerUser(userRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdUser);
    }

    @Operation(summary = "Authenticate user",
            description = "Authenticates user credentials and generates a JWT access token.")
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){
        LoginResponse response = userService.login(loginRequest);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}
