package com.pgplatform.backend.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.dto.ForgotPasswordRequest;
import com.pgplatform.backend.auth.dto.ForgotPasswordResponse;
import com.pgplatform.backend.auth.dto.LoginRequest;
import com.pgplatform.backend.auth.dto.LoginResponse;
import com.pgplatform.backend.auth.dto.RegisterRequest;
import com.pgplatform.backend.auth.dto.RegisterResponse;
import com.pgplatform.backend.auth.dto.ResetPasswordRequest;
import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.security.JwtService;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private OtpService otpService;

    @Autowired
    private JwtService jwtService;

    public RegisterResponse registerUser(RegisterRequest request) {

        // Check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            return new RegisterResponse(
                    null,
                    "Email already exists"
            );
        }

        // Check duplicate phone number
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            return new RegisterResponse(
                    null,
                    "Phone number already exists"
            );
        }

        // Create User
        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setVerified(false);

        // Save User
        User savedUser = userRepository.save(user);

        // Generate OTP
        String otp = otpService.generateOtp(savedUser.getId());

        System.out.println("Generated OTP : " + otp);

        return new RegisterResponse(
                savedUser.getId(),
                "User registered successfully"
        );
    }

    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {

            return new LoginResponse(
                    null,
                    "User not found",
                    null,
                    null,
                    null,
                    null
            );
        }

        if (!user.isVerified()) {

            return new LoginResponse(
                    null,
                    "Please verify OTP first",
                    null,
                    null,
                    null,
                    null
            );
        }

        boolean passwordMatch = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (!passwordMatch) {

            return new LoginResponse(
                    null,
                    "Invalid password",
                    null,
                    null,
                    null,
                    null
            );
        }

        String token = jwtService.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return new LoginResponse(
                token,
                "Login successful",
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().name()
        );
    }
    public ForgotPasswordResponse forgotPassword(
            ForgotPasswordRequest request
    ) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {

            return new ForgotPasswordResponse(
                    null,
                    "User not found"
            );

        }

        String otp = otpService.generateOtp(
                user.getId()
        );

        System.out.println(
                "Forgot Password OTP : " + otp
        );

        return new ForgotPasswordResponse(
                user.getId(),
                "OTP sent successfully"
        );

    }
    public String resetPassword(ResetPasswordRequest request) {


        User user = userRepository
                .findById(request.getUserId())
                .orElse(null);


        if(user == null) {

            return "User not found";

        }


        String otpResult =
                otpService.verifyOtp(
                        request.getUserId(),
                        request.getOtp()
                );


        if(!otpResult.equals(
                "OTP verified successfully"
        )) {

            return otpResult;

        }


        user.setPassword(
                passwordEncoder.encode(
                        request.getNewPassword()
                )
        );


        userRepository.save(user);


        return "Password reset successfully";

    }	
}