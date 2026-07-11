package com.pgplatform.backend.booking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.pgplatform.backend.booking.dto.BookingRequest;
import com.pgplatform.backend.booking.service.BookingService;

@RestController
@RequestMapping("/api/customer/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/create")
    public String createBooking(
            @RequestBody BookingRequest request,
            Authentication authentication
    ) {

        return bookingService.createBooking(
                request,
                authentication
        );

    }

}