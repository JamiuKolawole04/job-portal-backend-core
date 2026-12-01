package com.jay.job.payload;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {
    @NotBlank(message = "Password is mandatory")
    private String password;

    @Email(message = "Email must be a valid email")
    @NotBlank(message = "Email is mandatory")
    private String email;
}
