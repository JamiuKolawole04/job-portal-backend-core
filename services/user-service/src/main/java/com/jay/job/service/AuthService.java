package com.jay.job.service;

import com.jay.job.payload.AuthResponse;
import com.jay.job.payload.LoginRequest;
import com.jay.job.payload.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);
    AuthResponse login(LoginRequest request);
}
