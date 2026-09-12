package com.pgplatform.backend.auth.dto;

public class ForgotPasswordResponse {

    private Long userId;

    private String message;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public ForgotPasswordResponse(Long userId, String message) {
		super();
		this.userId = userId;
		this.message = message;
	}
	public ForgotPasswordResponse()
	{
	}
}
	
    // Constructors
    // Getters
    // Setters