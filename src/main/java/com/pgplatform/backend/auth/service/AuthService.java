package com.pgplatform.backend.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.dto.RegisterRequest;
import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.auth.dto.LoginRequest;
import com.pgplatform.backend.auth.dto.LoginResponse;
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

    public String registerUser(RegisterRequest request) {

        // Check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already exists";
        }

        // Check duplicate phone number
        if (userRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            return "Phone number already exists";
        }

        // Convert DTO to Entity
        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setVerified(false);
        // Save user
      User savedUser =  userRepository.save(user);
      String otp = otpService.generateOtp(
    	        savedUser.getId());
      
      System.out.println(
    	        "Generated OTP : " + otp
    	);
      

        return "User registered successfully";
    }
    public LoginResponse login(LoginRequest request) {


        User user = userRepository
                .findByEmail(request.getEmail())
                .orElse(null);



        if(user == null) {

            return new LoginResponse(
                    null,
                    "User not found"
            );

        }



        if(!user.isVerified()) {

            return new LoginResponse(
                    null,
                    "Please verify OTP first"
            );

        }



        boolean passwordMatch =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );


        if(!passwordMatch) {

            return new LoginResponse(
                    null,
                    "Invalid password"
            );

        }



        String token =
                jwtService.generateToken(
                        user.getEmail(),
                        user.getRole()
                );



        return new LoginResponse(
                token,
                "Login successful"
        );

    }
}