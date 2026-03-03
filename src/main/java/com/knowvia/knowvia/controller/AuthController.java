package com.knowvia.knowvia.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.knowvia.knowvia.dto.LoginRequest;
import com.knowvia.knowvia.dto.RegisterRequest;
import com.knowvia.knowvia.entity.User;
import com.knowvia.knowvia.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {

        User user = userService.login(
                loginRequest.getEmail(),
                loginRequest.getPassword()
        );

        if (user == null) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());

        // 🔥 ADD THESE TWO LINES
        response.put("name", user.getName());
        response.put("profileImage", user.getProfileImage());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        User user = userService.register(
                request.getEmail(),
                request.getPassword(),
                request.getRole(),
                request.getName()
        );

        if (user == null) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Map<String, Object> response = new HashMap<>();
        response.put("id", user.getId());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());

        // 🔥 Also add here
        response.put("name", user.getName());
        response.put("profileImage", user.getProfileImage());

        return ResponseEntity.ok(response);
    }
}