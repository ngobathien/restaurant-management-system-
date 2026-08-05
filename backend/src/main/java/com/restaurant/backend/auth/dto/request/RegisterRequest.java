package com.restaurant.backend.auth.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Email is required")
    @Email(message = "Email invalid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password minimum 6 characters")
    private String password;

    private String phoneNumber;

    @NotBlank(message = "Full name is required")
    private String fullName;
}
