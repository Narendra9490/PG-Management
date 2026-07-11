package com.pgplatform.backend.booking.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.booking.dto.BookingRequest;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.booking.enums.BookingStatus;
import com.pgplatform.backend.booking.repository.BookingRepository;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.room.entity.Room;
import com.pgplatform.backend.room.repository.RoomRepository;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private RoomRepository roomRepository;

    public String createBooking(
            BookingRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow();

        PG pg = pgRepository
                .findById(request.getPgId())
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        Room room = roomRepository
                .findById(request.getRoomId())
                .orElseThrow(() ->
                        new RuntimeException("Room not found"));

        if (room.getAvailableBeds() <= 0) {
            throw new RuntimeException("No beds available");
        }

        Booking booking = new Booking();

        booking.setCustomer(customer);
        booking.setPg(pg);
        booking.setRoom(room);
        booking.setStatus(BookingStatus.PENDING);
        booking.setBookingDate(LocalDateTime.now());

        bookingRepository.save(booking);

        return "Booking request sent successfully";
    }

}