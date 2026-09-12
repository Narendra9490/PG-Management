package com.pgplatform.backend.payment.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.booking.entity.Booking;
import com.pgplatform.backend.booking.enums.BookingStatus;
import com.pgplatform.backend.booking.repository.BookingRepository;
import com.pgplatform.backend.exception.ResourceNotFoundException;
import com.pgplatform.backend.payment.dto.PaymentRequest;
import com.pgplatform.backend.payment.dto.PaymentResponse;
import com.pgplatform.backend.payment.entity.Payment;
import com.pgplatform.backend.payment.enums.PaymentStatus;
import com.pgplatform.backend.payment.repository.PaymentRepository;
import java.time.LocalDate;

import com.pgplatform.backend.monthlyrent.entity.MonthlyRent;
import com.pgplatform.backend.monthlyrent.enums.MonthlyRentStatus;
import com.pgplatform.backend.monthlyrent.repository.MonthlyRentRepository;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private MonthlyRentRepository monthlyRentRepository;

    // =========================================================
    // MAKE PAYMENT
    // =========================================================

    public PaymentResponse makePayment(
            PaymentRequest request,
            Authentication authentication
    ) {

        // Get logged-in customer
        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found"
                        )
                );

        // Find booking
        Booking booking = bookingRepository
                .findById(request.getBookingId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found"
                        )
                );

        // =====================================================
        // CHECK 1: BOOKING MUST BE APPROVED
        // =====================================================

        if (booking.getStatus() != BookingStatus.APPROVED) {

            throw new RuntimeException(
                    "Payment is allowed only for approved bookings."
            );
        }

        // =====================================================
        // CHECK 2: BOOKING MUST BELONG TO LOGGED-IN CUSTOMER
        // =====================================================

        if (!booking.getCustomer().getId().equals(customer.getId())) {

            throw new RuntimeException(
                    "You cannot pay for another customer's booking."
            );
        }

        // =====================================================
        // CHECK 3: PREVENT DUPLICATE PAYMENT
        // =====================================================

        Optional<Payment> existingPayment =
                paymentRepository.findByBooking(booking);

        if (existingPayment.isPresent()) {

            throw new RuntimeException(
                    "Payment already completed for this booking."
            );
        }

        // =====================================================
        // CREATE PAYMENT
        // =====================================================

        Payment payment = new Payment();

        payment.setBooking(booking);

        payment.setCustomer(customer);

        // Amount comes from the backend.
        // Customer cannot modify the amount from frontend.
        payment.setAmount(
                booking.getPg().getMonthlyRent()
        );

        // Payment method selected by customer
        payment.setPaymentMethod(
                request.getPaymentMethod()
        );

        // =====================================================
        // TEMPORARY PAYMENT SUCCESS
        // =====================================================
        // This is currently a simulated payment.
        // Later Razorpay will handle the actual payment
        // and update this status.

        payment.setPaymentStatus(
                PaymentStatus.SUCCESS
        );

        // =====================================================
        // TEMPORARY TRANSACTION ID
        // =====================================================
        // Later this will be replaced with the real
        // Razorpay transaction/payment ID.

        payment.setTransactionId(
                UUID.randomUUID().toString()
        );

        // Payment date
        payment.setPaymentDate(
                LocalDateTime.now()
        );

        // Save payment
        paymentRepository.save(payment);
     // =========================================================
     // CREATE FIRST MONTHLY RENT RECORD
     // =========================================================

     MonthlyRent monthlyRent = new MonthlyRent();

     monthlyRent.setCustomer(customer);

     monthlyRent.setPg(booking.getPg());

     monthlyRent.setRoom(booking.getRoom());

     monthlyRent.setMonth(
             LocalDate.now().withDayOfMonth(1)
     );

     monthlyRent.setDueDate(
             LocalDate.now().plusMonths(1).withDayOfMonth(5)
     );

     monthlyRent.setRentAmount(
             payment.getAmount()
     );

     monthlyRent.setAmountPaid(
             payment.getAmount()
     );

     monthlyRent.setStatus(
             MonthlyRentStatus.PAID
     );

     monthlyRent.setPaymentDate(
             LocalDate.now()
     );

     monthlyRent.setPaymentMethod(
             payment.getPaymentMethod().name()
     );

     monthlyRent.setTransactionId(
             payment.getTransactionId()
     );

     monthlyRent.setNotes(
             "Initial monthly rent paid during booking payment."
     );

     monthlyRent.setCreatedAt(
             LocalDateTime.now()
     );

     monthlyRent.setUpdatedAt(
             LocalDateTime.now()
     );

     monthlyRentRepository.save(monthlyRent);

        // =====================================================
        // RETURN PAYMENT RESPONSE
        // =====================================================

        return new PaymentResponse(

                payment.getId(),

                booking.getId(),

                payment.getAmount(),

                payment.getPaymentMethod(),

                payment.getPaymentStatus(),

                payment.getTransactionId(),

                payment.getPaymentDate(),
                payment.getCustomer().getFullName(),
                payment.getCustomer().getPhoneNumber()

        );
    }

    // =========================================================
    // CUSTOMER PAYMENT HISTORY
    // =========================================================

    public List<PaymentResponse> getPaymentHistory(
            Authentication authentication
    ) {

        // Get logged-in customer
        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found"
                        )
                );

        // Get customer's payments
        List<Payment> payments =
                paymentRepository.findByCustomer(customer);

        List<PaymentResponse> response =
                new ArrayList<>();

        // Convert Payment entities to PaymentResponse
        for (Payment payment : payments) {

            response.add(

                    new PaymentResponse(

                            payment.getId(),

                            payment.getBooking().getId(),

                            payment.getAmount(),

                            payment.getPaymentMethod(),

                            payment.getPaymentStatus(),

                            payment.getTransactionId(),

                            payment.getPaymentDate(),
                            payment.getCustomer().getFullName(),
                            payment.getCustomer().getPhoneNumber()

                    )

            );
        }

        return response;
    }

    // =========================================================
    // GET PAYMENT BY ID
    // =========================================================

    public PaymentResponse getPaymentById(
            Long paymentId,
            Authentication authentication
    ) {

        // Get logged-in customer
        String email = authentication.getName();

        User customer = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found"
                        )
                );

        // Find payment
        Payment payment = paymentRepository
                .findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Payment not found"
                        )
                );

        // =====================================================
        // CHECK CUSTOMER OWNERSHIP
        // =====================================================

        if (!payment.getCustomer().getId().equals(customer.getId())) {

            throw new RuntimeException(
                    "You are not authorized to view this payment."
            );
        }

        // =====================================================
        // RETURN PAYMENT DETAILS
        // =====================================================

        return new PaymentResponse(

                payment.getId(),

                payment.getBooking().getId(),

                payment.getAmount(),

                payment.getPaymentMethod(),

                payment.getPaymentStatus(),

                payment.getTransactionId(),

                payment.getPaymentDate(),
                payment.getCustomer().getFullName(),
                payment.getCustomer().getPhoneNumber()

        );
    }
 // =========================================================
 // OWNER PAYMENT HISTORY
 // =========================================================

 public List<PaymentResponse> getOwnerPaymentHistory(
         Authentication authentication
 ) {

     String email = authentication.getName();

     User owner = userRepository
             .findByEmail(email)
             .orElseThrow(() ->
                     new ResourceNotFoundException(
                             "Owner not found"
                     )
             );

     List<Payment> payments =
             paymentRepository.findByBooking_Pg_Owner(owner);

     List<PaymentResponse> response =
             new ArrayList<>();

     for (Payment payment : payments) {

         response.add(
                 new PaymentResponse(

                         payment.getId(),

                         payment.getBooking().getId(),

                         payment.getAmount(),

                         payment.getPaymentMethod(),

                         payment.getPaymentStatus(),

                         payment.getTransactionId(),

                         payment.getPaymentDate(),
                         payment.getCustomer().getFullName(),
                         payment.getCustomer().getPhoneNumber()

                 )
         );
     }

     return response;
 }
}