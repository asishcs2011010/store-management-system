package com.asish.store_app.service;

import com.asish.store_app.dto.User.LoginRequest;
import com.asish.store_app.dto.User.RegisterRequest;
import com.asish.store_app.dto.User.UserResponse;
import com.asish.store_app.dto.auth.JwtResponse;
import com.asish.store_app.entity.User;
import com.asish.store_app.repository.UserRepo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
public class AuthService {

    @Autowired
    private  UserRepo userRepo;
    @Autowired
    private  PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    public JwtService jwtService;


    public ResponseEntity<Void> register(RegisterRequest registerRequest) {

        if (userRepo.existsByEmail(registerRequest.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPassword(Objects.requireNonNull(passwordEncoder.encode(registerRequest.getPassword())));
        user.setRole("ROLE_USER");

        userRepo.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    public User getUserByEmail(String email) {
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }



    public ResponseEntity<JwtResponse> login(LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),     // or username
                        loginRequest.getPassword()
                )
        );

        User user = userRepo.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        JwtResponse response = new JwtResponse(jwtService.generateToken(user));

        return ResponseEntity.ok(response);
    }
}
