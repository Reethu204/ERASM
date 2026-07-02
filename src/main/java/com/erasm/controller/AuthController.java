package com.erasm.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.request.AuthRequest;
import com.erasm.dto.request.EmployeeRequest;
import com.erasm.dto.response.AuthResponse;
import com.erasm.dto.response.EmployeeResponse;
import com.erasm.service.AuthService;
import jakarta.validation.Valid;
import com.erasm.dto.request.ChangePasswordRequest;


@RestController
@RequestMapping("/api/auth")
public class AuthController {


    private final AuthService authService;


    public AuthController(AuthService authService) {

        this.authService = authService;
    }



    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
           @Valid  @RequestBody AuthRequest request) {


        return ResponseEntity.ok(
                authService.login(request)
        );
    }
    @PostMapping("/logout")
    public ResponseEntity<String> logout() {

        authService.logout();

        return ResponseEntity.ok("Logged out successfully.");
    }

    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @Valid @RequestBody ChangePasswordRequest request) {

        authService.changePassword(request);

        return ResponseEntity.ok(
                "Password changed successfully.");
    }

    @PostMapping("/register")
    public ResponseEntity<EmployeeResponse> register(
             @Valid @RequestBody EmployeeRequest request) {


        return ResponseEntity.ok(
                authService.register(request)
        );
    }

}