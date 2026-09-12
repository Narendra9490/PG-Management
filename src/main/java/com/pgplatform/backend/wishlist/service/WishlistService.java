package com.pgplatform.backend.wishlist.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.wishlist.dto.WishlistResponse;
import com.pgplatform.backend.wishlist.entity.Wishlist;
import com.pgplatform.backend.wishlist.repository.WishlistRepository;

@Service
public class WishlistService {

    @Autowired
    private WishlistRepository wishlistRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGRepository pgRepository;
    public String addToWishlist(
            Long pgId,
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

        if (wishlistRepository
                .findByCustomerAndPg(customer, pg)
                .isPresent()) {

            return "PG already exists in wishlist";
        }

        Wishlist wishlist = new Wishlist();

        wishlist.setCustomer(customer);
        wishlist.setPg(pg);

        wishlistRepository.save(wishlist);

        return "PG added to wishlist successfully";
    }
    public List<WishlistResponse> getWishlist(Authentication authentication) {

        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        List<Wishlist> wishlist = wishlistRepository.findByCustomer(customer);

        List<WishlistResponse> response = new ArrayList<>();

        for (Wishlist item : wishlist) {

            PG pg = item.getPg();

            response.add(
                    new WishlistResponse(
                            item.getId(),
                            pg.getId(),
                            pg.getName(),
                            pg.getCity(),
                            pg.getMonthlyRent()
                    )
            );
        }

        return response;
    }
    public String removeFromWishlist(
            Long pgId,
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

        Wishlist wishlist = wishlistRepository
                .findByCustomerAndPg(customer, pg)
                .orElseThrow(() ->
                        new RuntimeException("Wishlist item not found"));

        wishlistRepository.delete(wishlist);

        return "PG removed from wishlist successfully";
    }

}