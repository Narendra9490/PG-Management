package com.pgplatform.backend.booking.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.booking.dto.BookingRequest;
import com.pgplatform.backend.booking.dto.BookingResponse;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.booking.enums.BookingStatus;
import com.pgplatform.backend.booking.repository.BookingRepository;
import com.pgplatform.backend.exception.ResourceNotFoundException;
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

    // ================= CREATE BOOKING =================

    public String createBooking(
            BookingRequest request,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer not found"));

        PG pg = pgRepository
                .findById(request.getPgId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("PG not found"));

        Room room = roomRepository
                .findById(request.getRoomId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Room not found"));

        // Make sure the room belongs to the selected PG
        if (!room.getPg().getId().equals(pg.getId())) {
            throw new RuntimeException(
                    "Selected room does not belong to this PG"
            );
        }

        // Make sure the room is active
        if (!room.isActive()) {
            throw new RuntimeException(
                    "This room is currently unavailable"
            );
        }

        // Make sure beds are available
        if (room.getAvailableBeds() <= 0) {
            throw new RuntimeException(
                    "No beds available"
            );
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
    // ================= OWNER VIEW PENDING BOOKINGS =================

    public List<BookingResponse> getPendingBookings(
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new ResourceNotFoundException("Owner not found"));
        List<PG> pgList = pgRepository.findByOwner(owner);

        List<BookingResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            List<Booking> bookings =
                    bookingRepository.findByPgAndStatus(
                            pg,
                            BookingStatus.PENDING
                    );

            for (Booking booking : bookings) {

                BookingResponse bookingResponse =
                        new BookingResponse(

                                booking.getId(),

                                booking.getCustomer().getFullName(),

                                booking.getCustomer().getEmail(),

                                booking.getPg().getName(),

                                booking.getRoom().getRoomNumber(),

                                booking.getStatus(),

                                booking.getBookingDate()

                        );

                response.add(bookingResponse);

            }

        }

        return response;
    }
    public String approveBooking(
            Long bookingId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new ResourceNotFoundException("Owner not found"));
        Booking booking = bookingRepository
                .findById(bookingId)
                .orElseThrow(() ->
                new ResourceNotFoundException("Booking not found"));
        if (!booking.getPg().getOwner().getId().equals(owner.getId())) {
            throw new RuntimeException("You are not authorized");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking already processed");
        }

        Room room = booking.getRoom();

        if (room.getAvailableBeds() <= 0) {
            throw new RuntimeException("No beds available");
        }

        room.setAvailableBeds(room.getAvailableBeds() - 1);

        booking.setStatus(BookingStatus.APPROVED);

        roomRepository.save(room);

        bookingRepository.save(booking);

        return "Booking approved successfully";
    }
    public String rejectBooking(
            Long bookingId,
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new ResourceNotFoundException("Owner not found"));
        Booking booking = bookingRepository
                .findById(bookingId)
                .orElseThrow(() ->
                new ResourceNotFoundException("Booking not found"));
        if (!booking.getPg().getOwner().getId().equals(owner.getId())) {
            throw new RuntimeException("You are not authorized");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking already processed");
        }

        booking.setStatus(BookingStatus.REJECTED);

        bookingRepository.save(booking);

        return "Booking rejected successfully";
    }
    public List<BookingResponse> getCustomerBookings(
            Authentication authentication
    ) {

        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new ResourceNotFoundException("Customer not found"));
        List<Booking> bookings =
                bookingRepository.findByCustomer(customer);

        List<BookingResponse> response = new ArrayList<>();

        for (Booking booking : bookings) {

            BookingResponse bookingResponse =
                    new BookingResponse(

                            booking.getId(),

                            booking.getCustomer().getFullName(),

                            booking.getCustomer().getEmail(),

                            booking.getPg().getName(),

                            booking.getRoom().getRoomNumber(),

                            booking.getStatus(),

                            booking.getBookingDate()

                    );

            response.add(bookingResponse);

        }

        return response;

    }
    public List<BookingResponse> getOwnerBookings(
            Authentication authentication
    ) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                new ResourceNotFoundException("Owner not found"));
        List<PG> pgList = pgRepository.findByOwner(owner);

        List<BookingResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            List<Booking> bookings =
                    bookingRepository.findByPg(pg);

            for (Booking booking : bookings) {

                BookingResponse bookingResponse =
                        new BookingResponse(

                                booking.getId(),

                                booking.getCustomer().getFullName(),

                                booking.getCustomer().getEmail(),

                                booking.getPg().getName(),

                                booking.getRoom().getRoomNumber(),

                                booking.getStatus(),

                                booking.getBookingDate()

                        );

                response.add(bookingResponse);

            }

        }

        return response;

    }

}