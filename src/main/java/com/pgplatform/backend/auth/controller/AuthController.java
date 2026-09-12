package com.pgplatform.backend.auth.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.auth.dto.ForgotPasswordRequest;
import com.pgplatform.backend.auth.dto.ForgotPasswordResponse;
import com.pgplatform.backend.auth.dto.LoginRequest;
import com.pgplatform.backend.auth.dto.LoginResponse;
import com.pgplatform.backend.auth.dto.RegisterRequest;
import com.pgplatform.backend.auth.dto.RegisterResponse;
import com.pgplatform.backend.auth.dto.ResetPasswordRequest;
import com.pgplatform.backend.auth.dto.VerifyOtpRequest;
import com.pgplatform.backend.auth.service.AuthService;
import com.pgplatform.backend.auth.service.OtpService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @Autowired
    private OtpService otpService;

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response =
                authService.registerUser(request);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @RequestBody VerifyOtpRequest request
    ) {

        String response = otpService.verifyOtp(
                request.getUserId(),
                request.getOtp()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {

        LoginResponse response =
                authService.login(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/resend-otp/{userId}")
    public ResponseEntity<String> resendOtp(
            @PathVariable Long userId
    ) {

        String response = otpService.resendOtp(userId);

        return ResponseEntity.ok(response);

    }
    @PostMapping("/forgot-password")
    public ResponseEntity<ForgotPasswordResponse> forgotPassword(
            @RequestBody ForgotPasswordRequest request
    ) {

        ForgotPasswordResponse response =
                authService.forgotPassword(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordRequest request
    ) {

        String response =
                authService.resetPassword(request);

        return ResponseEntity.ok(response);
    }
}