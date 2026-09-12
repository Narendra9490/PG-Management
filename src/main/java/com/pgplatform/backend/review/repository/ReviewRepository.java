package com.pgplatform.backend.review.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.review.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    // Get all reviews of a PG
    List<Review> findByPg(PG pg);

    // Check whether customer already reviewed the PG
    Optional<Review> findByCustomerAndPg(User customer, PG pg);

    // Calculate average rating of a PG
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.pg = ?1")
    Double getAverageRating(PG pg);
}