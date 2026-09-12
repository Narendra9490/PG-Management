package com.pgplatform.backend.auth.service;


import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.OtpVerification;
import com.pgplatform.backend.auth.repository.OtpVerificationRepository;
 
import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;

@Service
public class OtpService {


    @Autowired
    private OtpVerificationRepository otpRepository;

    @Autowired
    private UserRepository userRepository;

    public String generateOtp(Long userId) {


        // Generate 6 digit OTP

        String otp = String.valueOf(
                100000 + new Random().nextInt(900000)
        );
        
        



        OtpVerification otpVerification = new OtpVerification();


        otpVerification.setUserId(userId);

        otpVerification.setOtp(otp);


        // OTP valid for 5 minutes

        otpVerification.setExpiryTime(
                LocalDateTime.now().plusMinutes(5)
        );


        otpVerification.setVerified(false);


        otpVerification.setCreatedAt(
                LocalDateTime.now()
        );


        otpRepository.save(otpVerification);



        return otp;

    }
    public String verifyOtp(Long userId, String otp) {


        OtpVerification otpVerification =
                otpRepository.findByUserIdAndOtp(userId, otp)
                .orElse(null);



        if (otpVerification == null) {

            return "Invalid OTP";

        }
        if (otpVerification.isVerified()) {

            return "OTP already verified";

        }


        if (otpVerification.getExpiryTime()
                .isBefore(LocalDateTime.now())) {


            return "OTP expired";

        }



        otpVerification.setVerified(true);

        otpRepository.save(otpVerification);



        User user = userRepository
                .findById(userId)
                .orElse(null);



        if(user != null) {

            user.setVerified(true);

            userRepository.save(user);

        }



        return "OTP verified successfully";

    }
    public String resendOtp(Long userId) {

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        String otp = generateOtp(user.getId());

        System.out.println("Resent OTP : " + otp);

        return "OTP sent successfully";
    }

}