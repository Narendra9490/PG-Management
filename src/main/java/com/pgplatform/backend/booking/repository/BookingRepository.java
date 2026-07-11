package com.pgplatform.backend.booking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.booking.enums.BookingStatus;
import com.pgplatform.backend.pg.entity.PG;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Customer's bookings
    List<Booking> findByCustomer(User customer);

    // Bookings for a PG
    List<Booking> findByPg(PG pg);

    // Bookings by status
    List<Booking> findByStatus(BookingStatus status);

    // Bookings for a PG with a specific status
    List<Booking> findByPgAndStatus(PG pg, BookingStatus status);

}