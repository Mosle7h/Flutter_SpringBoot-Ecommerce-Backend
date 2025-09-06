package com.example.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    // Simulated user storage (for demonstration only)
    private Map<String, String> userStore = new HashMap<>();

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest) {
        // Basic validation
        if (registerRequest.getEmail() == null || registerRequest.getEmail().isEmpty() || 
            registerRequest.getPassword() == null || registerRequest.getPassword().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email and password must not be empty");
        }
        // Check if user already exists
        if (userStore.containsKey(registerRequest.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("User already exists with this email");
        }
        // Save user (simulate)
        userStore.put(registerRequest.getEmail(), registerRequest.getPassword());

        return ResponseEntity.ok("User registered successfully: " + registerRequest.getEmail());
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
        if (loginRequest.getEmail() == null || loginRequest.getEmail().isEmpty() || 
            loginRequest.getPassword() == null || loginRequest.getPassword().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email and password must not be empty");
        }
        // Check if user exists and password matches
        String storedPassword = userStore.get(loginRequest.getEmail());
        if (storedPassword == null || !storedPassword.equals(loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
        // In real app, generate a JWT or session token
        return ResponseEntity.ok("DummyTokenForUser:" + loginRequest.getEmail());
    }

    // DTOs to match Flutter structure
    static class RegisterRequest {
        private String email;
        private String password;
        private String name; // Added to match Flutter

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }

    static class LoginRequest {
        private String email;
        private String password;

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }
}