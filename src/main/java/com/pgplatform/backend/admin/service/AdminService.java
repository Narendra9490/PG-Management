package com.pgplatform.backend.admin.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.admin.dto.AdminBookingResponse;
import com.pgplatform.backend.admin.dto.AdminDashboardResponse;
import com.pgplatform.backend.admin.dto.AdminPaymentResponse;
import com.pgplatform.backend.admin.dto.AdminUserResponse;
import com.pgplatform.backend.auth.entity.Role;
import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.booking.repository.BookingRepository;
import com.pgplatform.backend.payment.entity.Payment;
import com.pgplatform.backend.payment.repository.PaymentRepository;
import com.pgplatform.backend.pg.dto.PGResponse;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.room.repository.RoomRepository;

@Service
public class AdminService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    public AdminDashboardResponse getDashboard() {

        long totalUsers = userRepository.count();

        long totalOwners = userRepository.countByRole(Role.OWNER);

        long totalCustomers = userRepository.countByRole(Role.CUSTOMER);

        long totalPGs = pgRepository.count();

        long totalRooms = roomRepository.count();

        long totalBookings = bookingRepository.count();

        return new AdminDashboardResponse(
                totalUsers,
                totalOwners,
                totalCustomers,
                totalPGs,
                totalRooms,
                totalBookings
        );
    }

    public List<AdminUserResponse> getAllUsers() {

        List<User> users = userRepository.findAll();

        List<AdminUserResponse> response = new ArrayList<>();

        for (User user : users) {

            response.add(
                    new AdminUserResponse(
                            user.getId(),
                            user.getFullName(),
                            user.getEmail(),
                            user.getPhoneNumber(),
                            user.getRole().name(),
                            user.isVerified()
                    )
            );
        }

        return response;
    }

    public String deleteUser(
            Long userId,
            Authentication authentication
    ) {

        String adminEmail = authentication.getName();

        User loggedInAdmin = userRepository
                .findByEmail(adminEmail)
                .orElseThrow(() ->
                        new RuntimeException("Admin not found"));

        User user = userRepository
                .findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Prevent admin from deleting their own account
        if (loggedInAdmin.getId().equals(user.getId())) {
            return "You cannot delete your own admin account";
        }

        userRepository.delete(user);

        return "User deleted successfully";
    }

    public List<PGResponse> getAllPGs() {

        List<PG> pgList = pgRepository.findAll();

        List<PGResponse> response = new ArrayList<>();

        for (PG pg : pgList) {

            response.add(
                    new PGResponse(
                            pg.getId(),
                            pg.getName(),
                            pg.getAddress(),
                            pg.getCity(),
                            pg.getDescription(),
                            pg.getMonthlyRent(),
                            pg.getTotalRooms(),
                            pg.getAvailableBeds(),
                            pg.isActive()
                    )
            );
        }

        return response;
    }

    public String deactivatePG(Long pgId) {

        PG pg = pgRepository
                .findById(pgId)
                .orElseThrow(() ->
                        new RuntimeException("PG not found"));

        pg.setActive(false);

        pgRepository.save(pg);

        return "PG deactivated successfully";
    }

    public List<AdminBookingResponse> getAllBookings() {

        List<Booking> bookings = bookingRepository.findAll();

        List<AdminBookingResponse> response = new ArrayList<>();

        for (Booking booking : bookings) {

            response.add(

                    new AdminBookingResponse(

                            booking.getId(),

                            booking.getCustomer().getFullName(),

                            booking.getPg().getName(),

                            booking.getPg().getOwner().getFullName(),

                            booking.getStatus().name()

                    )

            );

        }

        return response;
    }

    public List<AdminPaymentResponse> getAllPayments() {

        List<Payment> payments = paymentRepository.findAll();

        List<AdminPaymentResponse> response = new ArrayList<>();

        for (Payment payment : payments) {

            response.add(

                    new AdminPaymentResponse(

                            payment.getId(),

                            payment.getCustomer().getFullName(),

                            payment.getBooking().getPg().getName(),

                            payment.getAmount(),

                            payment.getPaymentMethod(),

                            payment.getPaymentStatus(),

                            payment.getTransactionId(),

                            payment.getPaymentDate()

                    )

            );

        }

        return response;
    }
}