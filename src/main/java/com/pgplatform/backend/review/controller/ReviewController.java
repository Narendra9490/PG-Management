package com.pgplatform.backend.review.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.review.dto.ReviewRequest;
import com.pgplatform.backend.review.dto.ReviewResponse;
import com.pgplatform.backend.review.service.ReviewService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customer/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping("/{pgId}")
    public String submitReview(
            @PathVariable Long pgId,
            @Valid @RequestBody ReviewRequest request,
            Authentication authentication
    ) {

        return reviewService.submitReview(
                pgId,
                request,
                authentication
        );
    }
    @GetMapping("/{pgId}")
    public List<ReviewResponse> getReviews(
            @PathVariable Long pgId
    ) {

        return reviewService.getReviews(pgId);

    }
    @GetMapping("/{pgId}/average-rating")
    public Double getAverageRating(
            @PathVariable Long pgId
    ) {

        return reviewService.getAverageRating(pgId);

    }

}