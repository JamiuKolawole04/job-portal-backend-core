package com.jay.job.controller;


import com.jay.job.dto.response.UserResponse;
import com.jay.job.mapper.UserMapper;
import com.jay.job.model.User;
import com.jay.job.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile(@RequestHeader("X-User-Email") String email) {
        User user = userService.getUserByEmail(email);

        return ResponseEntity.ok(UserMapper.toDto(user));
    }
}
