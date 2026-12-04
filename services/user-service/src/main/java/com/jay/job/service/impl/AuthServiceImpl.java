package com.jay.job.service.impl;

import com.jay.job.domain.UserRole;
import com.jay.job.domain.UserStatus;
import com.jay.job.mapper.UserMapper;
import com.jay.job.model.User;
import com.jay.job.payload.AuthResponse;
import com.jay.job.payload.LoginRequest;
import com.jay.job.payload.SignupRequest;
import com.jay.job.repository.UserRepository;
import com.jay.job.security.CustomUserDetailsService;
import com.jay.job.security.JwtProvider;
import com.jay.job.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserDetailsService customUserDetailsService;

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
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .phone(request.getPhone())
                .lastLoginAt(LocalDateTime.now())
                .status(UserStatus.ACTIVE)
                .build();

        User savedUser = userRepository.save(user);

        Authentication authentication = new UsernamePasswordAuthenticationToken(user.getEmail(), user.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = jwtProvider.generateToken(authentication, savedUser.getId());

        AuthResponse res = new AuthResponse();
        res.setTitle("Welcome "+savedUser.getFullName());
        res.setMessage("Registered successfully");
        res.setJwt(jwt);
        res.setUser(UserMapper.toDto(savedUser));

        return res;
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication =  authenticate(request.getEmail(), request.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        User user = userRepository.findByEmail(request.getEmail());

        String jwt = jwtProvider.generateToken(authentication, user.getId());
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.save(user);

        AuthResponse res = new AuthResponse();
        res.setTitle("Welcome back "+user.getFullName());
        res.setMessage("Login successfully");
        res.setJwt(jwt);
        res.setUser(UserMapper.toDto(user));

        return res;
    }

    private Authentication authenticate(String email, String password) {
        UserDetails userDetails ;

        try {
            userDetails =  customUserDetailsService.loadUserByUsername(email);
        } catch(UsernameNotFoundException ex) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }


        if (!passwordEncoder.matches(password, userDetails.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        }

        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }
}
