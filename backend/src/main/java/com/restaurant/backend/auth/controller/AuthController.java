package com.restaurant.backend.auth.controller;

import com.restaurant.backend.auth.dto.request.RegisterRequest;
import com.restaurant.backend.auth.dto.response.RegisterResponse;
import com.restaurant.backend.auth.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

//    register new user account
    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);
    }



}
