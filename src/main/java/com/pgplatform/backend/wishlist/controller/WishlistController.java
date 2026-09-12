package com.pgplatform.backend.wishlist.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.wishlist.dto.WishlistResponse;
import com.pgplatform.backend.wishlist.service.WishlistService;

@RestController
@RequestMapping("/api/customer/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    // Add PG to Wishlist
    @PostMapping("/add/{pgId}")
    public String addToWishlist(
            @PathVariable Long pgId,
            Authentication authentication
    ) {

        return wishlistService.addToWishlist(
                pgId,
                authentication
        );
    }

    // Get Customer Wishlist
    @GetMapping
    public List<WishlistResponse> getWishlist(
            Authentication authentication
    ) {

        return wishlistService.getWishlist(authentication);
    }

    // Remove PG from Wishlist
    @DeleteMapping("/remove/{pgId}")
    public String removeFromWishlist(
            @PathVariable Long pgId,
            Authentication authentication
    ) {

        return wishlistService.removeFromWishlist(
                pgId,
                authentication
        );
    }
}