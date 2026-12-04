package com.jay.job.service;

import com.jay.job.dto.response.UserResponse;
import com.jay.job.model.User;
import com.jay.job.payload.UpdateUserRequest;

import java.util.List;

public interface UserService {
    User getUserByEmail(String email);
    User getUserById(Long id);
    List<User> getAllUsers();
    UserResponse updateProfile(String email, UpdateUserRequest request);

    // admin actions
    UserResponse suspendUser(Long id);
    UserResponse activateUser(Long id);
    UserResponse deleteUser(Long id);


}
