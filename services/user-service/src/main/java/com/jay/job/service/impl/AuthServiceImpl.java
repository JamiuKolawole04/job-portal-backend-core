package com.jay.job.service.impl;

import com.jay.job.domain.UserRole;
import com.jay.job.mapper.UserMapper;
import com.jay.job.model.User;
import com.jay.job.payload.AuthResponse;
import com.jay.job.payload.LoginRequest;
import com.jay.job.payload.SignupRequest;
import com.jay.job.repository.UserRepository;
import com.jay.job.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    @Override
    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw  new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if (request.getRole() == UserRole.ADMIN) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot self-register as role admin");
        }


        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(request.getPassword())
                .role(request.getRole())
                .phone(request.getPhone())
                .lastLoginAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);

        AuthResponse res = new AuthResponse();
        res.setTitle("Welcome "+savedUser.getFullName());
        res.setMessage("Registered successfully");
        res.setJwt("jwt");
        res.setUser(UserMapper.toDto(savedUser));

        return res;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
