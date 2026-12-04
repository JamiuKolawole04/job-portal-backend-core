package com.jay.job.controller;

import com.jay.job.dto.response.UserResponse;
import com.jay.job.mapper.UserMapper;
import com.jay.job.model.User;
import com.jay.job.payload.UpdateUserRequest;
import com.jay.job.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping("/profile")
    public ResponseEntity<UserResponse> updateProfile(@RequestHeader("X-User-Email") String email,
                                                      @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(userService.updateProfile(email, request));
    }

    @GetMapping("/{userId}")
    public  ResponseEntity<UserResponse> getUserById(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(UserMapper.toDto(user));
    }

    @GetMapping("/")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<User> users = userService.getAllUsers();

        return ResponseEntity.ok(UserMapper.toDto(users));
    }

    @PatchMapping("/{userId}/suspend")
    public ResponseEntity<UserResponse> suspendUser(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.suspendUser(userId));
    }

    @PatchMapping("/{userId}/activate")
    public ResponseEntity<UserResponse> activateUser(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.activateUser(userId));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<UserResponse> deleteUser(@PathVariable Long userId) {
        return  ResponseEntity.ok(userService.deleteUser(userId));
    }
}
