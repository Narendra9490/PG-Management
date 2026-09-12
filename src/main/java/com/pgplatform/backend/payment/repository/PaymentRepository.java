package com.pgplatform.backend.payment.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.payment.entity.Payment;
import com.pgplatform.backend.payment.enums.PaymentMethod;
import com.pgplatform.backend.payment.enums.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Find payment for a booking
    Optional<Payment> findByBooking(Booking booking);

    // Customer payment history
    List<Payment> findByCustomer(User customer);

    // Find payments by status
    List<Payment> findByPaymentStatus(PaymentStatus status);

    // Find payments by payment method
    List<Payment> findByPaymentMethod(PaymentMethod paymentMethod);

    // Find payments between two dates
    List<Payment> findByPaymentDateBetween(
            LocalDateTime startDate,
            LocalDateTime endDate
    );
    List<Payment> findByCustomerAndPaymentStatus(
            User customer,
            PaymentStatus paymentStatus
    );
    List<Payment> findByBooking_Pg_Owner(User owner);

}