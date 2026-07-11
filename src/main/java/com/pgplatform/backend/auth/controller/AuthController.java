package com.pgplatform.backend.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.pgplatform.backend.auth.dto.RegisterRequest;
import com.pgplatform.backend.auth.service.AuthService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.pgplatform.backend.auth.dto.VerifyOtpRequest;
import com.pgplatform.backend.auth.service.OtpService;

import com.pgplatform.backend.auth.dto.LoginRequest;
import com.pgplatform.backend.auth.dto.LoginResponse;

@RestController
@RequestMapping("/api/auth")
public class AuthController {


    @Autowired
    private AuthService authService;
    
    @Autowired
    private OtpService otpService;


    @PostMapping("/register")
    public ResponseEntity<String> register(
            @Valid @RequestBody RegisterRequest request) {

        String response = authService.registerUser(request);

        return ResponseEntity.ok(response);
    }
    @PostMapping("/verify-otp")
    public String verifyOtp(
            @RequestBody VerifyOtpRequest request
    ) {


        return otpService.verifyOtp(
                request.getUserId(),
                request.getOtp()
        );

    }
    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request
    ) {

        return authService.login(request);

    }

}