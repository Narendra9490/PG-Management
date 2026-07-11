package com.pgplatform.backend.auth.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class OtpVerification {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long userId;


    private String otp;


    private LocalDateTime expiryTime;


    private boolean verified;


    private LocalDateTime createdAt;



    public OtpVerification() {

    }



    public Long getId() {
        return id;
    }



    public void setId(Long id) {
        this.id = id;
    }



    public Long getUserId() {
        return userId;
    }



    public void setUserId(Long userId) {
        this.userId = userId;
    }



    public String getOtp() {
        return otp;
    }



    public void setOtp(String otp) {
        this.otp = otp;
    }



    public LocalDateTime getExpiryTime() {
        return expiryTime;
    }



    public void setExpiryTime(LocalDateTime expiryTime) {
        this.expiryTime = expiryTime;
    }



    public boolean isVerified() {
        return verified;
    }



    public void setVerified(boolean verified) {
        this.verified = verified;
    }



    public LocalDateTime getCreatedAt() {
        return createdAt;
    }



    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

}