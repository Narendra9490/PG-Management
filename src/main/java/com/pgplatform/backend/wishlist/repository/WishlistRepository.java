package com.pgplatform.backend.wishlist.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.wishlist.entity.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    // Get all wishlist items of a customer
    List<Wishlist> findByCustomer(User customer);

    // Check if a PG is already in customer's wishlist
    Optional<Wishlist> findByCustomerAndPg(User customer, PG pg);

    // Delete a wishlist item
    void deleteByCustomerAndPg(User customer, PG pg);
}