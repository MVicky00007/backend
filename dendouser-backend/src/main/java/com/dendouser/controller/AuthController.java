package com.dendouser.controller;

import com.dendouser.dto.request.SendOtpRequest;
import com.dendouser.dto.request.VerifyOtpRequest;
import com.dendouser.dto.response.ApiResponse;
import com.dendouser.dto.response.AuthResponse;
import com.dendouser.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/send-otp")
    public ResponseEntity<ApiResponse<String>> sendOtp(@Valid @RequestBody SendOtpRequest request) {
        authService.sendOtp(request.getPhone());
        return ResponseEntity.ok(ApiResponse.success("OTP sent successfully", "OTP sent to " + request.getPhone()));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse<AuthResponse>> verifyOtp(@Valid @RequestBody VerifyOtpRequest request) {
        AuthResponse authResponse = authService.verifyOtpAndLogin(request.getPhone(), request.getOtp());
        String message = authResponse.isNewUser() ? "Account created successfully" : "Login successful";
        return ResponseEntity.ok(ApiResponse.success(message, authResponse));
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<String>> logout() {
        // JWT is stateless — client should discard the token
        return ResponseEntity.ok(ApiResponse.success("Logged out successfully", null));
    }
}
