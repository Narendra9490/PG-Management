package com.pgplatform.backend.dashboard.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.booking.enums.BookingStatus;
import com.pgplatform.backend.booking.repository.BookingRepository;
import com.pgplatform.backend.dashboard.dto.DashboardResponse;
import com.pgplatform.backend.exception.ResourceNotFoundException;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private BookingRepository bookingRepository;
    
    public DashboardResponse getOwnerDashboard(Authentication authentication) {

        String email = authentication.getName();

        User owner = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        List<PG> pgList = pgRepository.findByOwner(owner);

        int totalPGs = pgList.size();
        int totalRooms = 0;
        int totalAvailableBeds = 0;
        int pendingBookings = 0;
        int approvedBookings = 0;
        int rejectedBookings = 0;

        for (PG pg : pgList) {

            totalRooms += pg.getTotalRooms();
            totalAvailableBeds += pg.getAvailableBeds();

            List<Booking> bookings = bookingRepository.findByPg(pg);

            for (Booking booking : bookings) {

                if (booking.getStatus() == BookingStatus.PENDING) {
                    pendingBookings++;
                }
                else if (booking.getStatus() == BookingStatus.APPROVED) {
                    approvedBookings++;
                }
                else if (booking.getStatus() == BookingStatus.REJECTED) {
                    rejectedBookings++;
                }

            }

        }

        return new DashboardResponse(
                totalPGs,
                totalRooms,
                totalAvailableBeds,
                pendingBookings,
                approvedBookings,
                rejectedBookings
        );
    }

}