package com.example.TaskManagement.controller;

import com.example.TaskManagement.dto.AuthRequest;
import com.example.TaskManagement.repository.UserRepository;
import com.example.TaskManagement.service.AuthService;
import com.example.TaskManagement.utils.JwtUtils;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private UserRepository userRepository;
    private AuthService authService;
    private JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(
            @RequestBody AuthRequest userData) {

        String username = userData.getUsername();
        String password = userData.getPassword();

        String result = authService.registerUser(username, password);

        if (result.equals("Username already exists")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(result);
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }



    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
            @RequestBody AuthRequest userData) {

        String username = userData.getUsername();
        String password = userData.getUsername();

        String result = authService.loginUser(username, password);

        if (result.equals("Invalid username or password")) {
            return new ResponseEntity<>(result, HttpStatus.UNAUTHORIZED);
        }

        return ResponseEntity.ok(result);
    }
}
