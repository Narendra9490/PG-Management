package com.pgplatform.backend.review.dto;

import java.time.LocalDateTime;

public class ReviewResponse {

    private Long reviewId;
    private String customerName;
    private Integer rating;
    private String review;
    private LocalDateTime createdAt;

    public ReviewResponse() {
    }

    public ReviewResponse(
            Long reviewId,
            String customerName,
            Integer rating,
            String review,
            LocalDateTime createdAt) {

        this.reviewId = reviewId;
        this.customerName = customerName;
        this.rating = rating;
        this.review = review;
        this.createdAt = createdAt;
    }

    public Long getReviewId() {
        return reviewId;
    }

    public void setReviewId(Long reviewId) {
        this.reviewId = reviewId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}