package com.pgplatform.backend.review.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.booking.repository.BookingRepository;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.review.dto.ReviewRequest;
import com.pgplatform.backend.review.dto.ReviewResponse;
import com.pgplatform.backend.review.entity.Review;
import com.pgplatform.backend.review.repository.ReviewRepository;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private BookingRepository bookingRepository;
    public String submitReview(
            Long pgId,
            ReviewRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        PG pg = pgRepository
                .findById(pgId)
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        // Check whether customer already reviewed this PG
        if (reviewRepository.findByCustomerAndPg(customer, pg).isPresent()) {

            return "You have already reviewed this PG";
        }

        Review review = new Review();

        review.setCustomer(customer);
        review.setPg(pg);
        review.setRating(request.getRating());
        review.setReview(request.getReview());
        review.setCreatedAt(LocalDateTime.now());

        reviewRepository.save(review);

        return "Review submitted successfully";
    }
    public List<ReviewResponse> getReviews(Long pgId) {

        PG pg = pgRepository
                .findById(pgId)
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        List<Review> reviews = reviewRepository.findByPg(pg);

        List<ReviewResponse> response = new ArrayList<>();

        for (Review review : reviews) {

            response.add(

                    new ReviewResponse(

                            review.getId(),

                            review.getCustomer().getFullName(),

                            review.getRating(),

                            review.getReview(),

                            review.getCreatedAt()

                    )

            );

        }

        return response;
    }
    public Double getAverageRating(Long pgId) {

        PG pg = pgRepository
                .findById(pgId)
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        Double average = reviewRepository.getAverageRating(pg);

        if (average == null) {
            return 0.0;
        }

        return Math.round(average * 10.0) / 10.0;
    }

}