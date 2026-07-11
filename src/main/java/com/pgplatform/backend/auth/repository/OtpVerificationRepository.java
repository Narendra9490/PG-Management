package com.pgplatform.backend.auth.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pgplatform.backend.auth.entity.OtpVerification;



@Repository
public interface OtpVerificationRepository 
        extends JpaRepository<OtpVerification, Long> {



    Optional<OtpVerification> findByUserIdAndOtp(
            Long userId,
            String otp
    );


}