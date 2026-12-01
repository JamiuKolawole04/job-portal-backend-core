package com.jay.job.service.impl;

import com.jay.job.payload.AuthResponse;
import com.jay.job.payload.LoginRequest;
import com.jay.job.payload.SignupRequest;
import com.jay.job.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponse signup(SignupRequest request) {
        return null;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        return null;
    }
}
