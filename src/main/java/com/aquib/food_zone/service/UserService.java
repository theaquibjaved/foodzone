package com.aquib.food_zone.service;

import com.aquib.food_zone.dto.request.LoginRequest;
import com.aquib.food_zone.dto.request.UserRequest;
import com.aquib.food_zone.dto.response.LoginResponse;
import com.aquib.food_zone.dto.response.UserResponse;
import com.aquib.food_zone.entity.Donor;
import com.aquib.food_zone.entity.User;
import com.aquib.food_zone.enums.Role;
import com.aquib.food_zone.exception.ConflictException;
import com.aquib.food_zone.repository.DonorRepository;
import com.aquib.food_zone.repository.UserRepository;
import com.aquib.food_zone.security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final DonorRepository donorRepository;

    @Transactional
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

        Donor donor = new Donor();
        donor.setUser(savedUser);
        savedUser.setDonor(donor);
        donor.setName(savedUser.getName());
        donor.setCity(request.getCity());

        Donor savedDonor = donorRepository.save(donor);
        log.info("Donor created successfully with ID: {}", savedDonor.getId());

        UserResponse response = new UserResponse();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setEmail(savedUser.getEmail());
        response.setRole(savedUser.getRole());

        return response;
    }

    public LoginResponse login(LoginRequest request){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String token = jwtService.generateToken(user);

        LoginResponse response = new LoginResponse();
        response.setAccessToken(token);
        response.setUserId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());

        return response;
    }
}
