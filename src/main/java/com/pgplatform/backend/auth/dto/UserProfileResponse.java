package com.pgplatform.backend.auth.dto;

public class UserProfileResponse {

    private Long id;

    private String fullName;

    private String email;

    private String phoneNumber;

    private String role;

    private boolean verified;


    public UserProfileResponse(
            Long id,
            String fullName,
            String email,
            String phoneNumber,
            String role,
            boolean verified
    ) {

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.role = role;
        this.verified = verified;
    }


    public Long getId() {
        return id;
    }


    public String getFullName() {
        return fullName;
    }


    public String getEmail() {
        return email;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }


    public String getRole() {
        return role;
    }


    public boolean isVerified() {
        return verified;
    }
}