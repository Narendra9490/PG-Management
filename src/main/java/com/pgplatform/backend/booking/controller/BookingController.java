package com.pgplatform.backend.booking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.pgplatform.backend.booking.dto.BookingRequest;
import com.pgplatform.backend.booking.dto.BookingResponse;
import com.pgplatform.backend.booking.service.BookingService;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // ==========================
    // CUSTOMER APIs
    // ==========================

    // Create Booking
    @PostMapping("/customer/booking/create")
    public String createBooking(
            @RequestBody BookingRequest request,
            Authentication authentication
    ) {

        return bookingService.createBooking(
                request,
                authentication
        );
    }

    // Customer Booking History
    @GetMapping("/customer/bookings")
    public List<BookingResponse> getCustomerBookings(
            Authentication authentication
    ) {

        return bookingService.getCustomerBookings(authentication);
    }

    // ==========================
    // OWNER APIs
    // ==========================

    // View Pending Bookings
    @GetMapping("/owner/booking/pending")
    public List<BookingResponse> getPendingBookings(
            Authentication authentication
    ) {

        return bookingService.getPendingBookings(authentication);
    }

    // Approve Booking
    @PutMapping("/owner/booking/approve/{bookingId}")
    public String approveBooking(
            @PathVariable Long bookingId,
            Authentication authentication
    ) {

        return bookingService.approveBooking(
                bookingId,
                authentication
        );
    }

    // Reject Booking
    @PutMapping("/owner/booking/reject/{bookingId}")
    public String rejectBooking(
            @PathVariable Long bookingId,
            Authentication authentication
    ) {

        return bookingService.rejectBooking(
                bookingId,
                authentication
        );
    }

    // Owner Booking History
    @GetMapping("/owner/bookings")
    public List<BookingResponse> getOwnerBookings(
            Authentication authentication
    ) {

        return bookingService.getOwnerBookings(authentication);
    }

}