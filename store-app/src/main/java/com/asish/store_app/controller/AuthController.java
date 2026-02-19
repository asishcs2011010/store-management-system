package com.asish.store_app.controller;

import com.asish.store_app.dto.User.LoginRequest;
import com.asish.store_app.dto.User.RegisterRequest;
import com.asish.store_app.dto.User.UserResponse;
import com.asish.store_app.dto.auth.JwtResponse;
import com.asish.store_app.entity.User;
import com.asish.store_app.service.AuthService;

import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    public AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest registerRequest)
    {
        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody LoginRequest loginRequest)
    {
        return authService.login(loginRequest);
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(Authentication authentication) {

        String email = authentication.getName(); // from JWT

        User user = authService.getUserByEmail(email);

        UserResponse response = new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.getRole()
        );

        return ResponseEntity.ok(response);
    }
}
