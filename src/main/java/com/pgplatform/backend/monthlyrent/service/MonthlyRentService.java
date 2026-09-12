package com.pgplatform.backend.monthlyrent.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.auth.repository.UserRepository;
import com.pgplatform.backend.exception.ResourceNotFoundException;
import com.pgplatform.backend.monthlyrent.dto.MonthlyRentRequest;
import com.pgplatform.backend.monthlyrent.dto.MonthlyRentResponse;
import com.pgplatform.backend.monthlyrent.entity.MonthlyRent;
import com.pgplatform.backend.monthlyrent.enums.MonthlyRentStatus;
import com.pgplatform.backend.monthlyrent.repository.MonthlyRentRepository;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.pg.repository.PGRepository;
import com.pgplatform.backend.room.entity.Room;
import com.pgplatform.backend.room.repository.RoomRepository;

@Service
public class MonthlyRentService {

    @Autowired
    private MonthlyRentRepository monthlyRentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PGRepository pgRepository;

    @Autowired
    private RoomRepository roomRepository;


    // =========================================================
    // CREATE MONTHLY RENT
    // OWNER
    // =========================================================

    public MonthlyRentResponse createMonthlyRent(
            MonthlyRentRequest request,
            Authentication authentication
    ) {

        User owner = getLoggedInUser(authentication);

        PG pg = pgRepository
                .findByIdAndOwner(request.getPgId(), owner)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "PG not found or you are not the owner"
                        )
                );

        User customer = userRepository
                .findById(request.getCustomerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Customer not found"
                        )
                );

        Room room = roomRepository
                .findById(request.getRoomId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found"
                        )
                );

        if (!room.getPg().getId().equals(pg.getId())) {
            throw new RuntimeException(
                    "Room does not belong to this PG"
            );
        }

        if (request.getMonth() == null) {
            throw new RuntimeException(
                    "Month is required"
            );
        }

        if (request.getDueDate() == null) {
            throw new RuntimeException(
                    "Due date is required"
            );
        }

        if (request.getRentAmount() == null ||
                request.getRentAmount() < 0) {

            throw new RuntimeException(
                    "Invalid rent amount"
            );
        }

        // Prevent duplicate monthly rent
        if (monthlyRentRepository
                .findByCustomerAndRoomAndMonth(
                        customer,
                        room,
                        request.getMonth()
                )
                .isPresent()) {

            throw new RuntimeException(
                    "Monthly rent already exists for this customer for this month"
            );
        }

        Double amountPaid =
                request.getAmountPaid() == null
                        ? 0.0
                        : request.getAmountPaid();

        if (amountPaid < 0) {
            throw new RuntimeException(
                    "Amount paid cannot be negative"
            );
        }

        if (amountPaid > request.getRentAmount()) {
            throw new RuntimeException(
                    "Amount paid cannot be greater than rent amount"
            );
        }

        MonthlyRent rent = new MonthlyRent();

        rent.setCustomer(customer);
        rent.setPg(pg);
        rent.setRoom(room);

        rent.setMonth(request.getMonth());
        rent.setDueDate(request.getDueDate());

        rent.setRentAmount(request.getRentAmount());
        rent.setAmountPaid(amountPaid);

        rent.setStatus(
                calculateStatus(
                        request.getRentAmount(),
                        amountPaid,
                        request.getDueDate()
                )
        );

        rent.setPaymentMethod(
                request.getPaymentMethod()
        );

        rent.setTransactionId(
                request.getTransactionId()
        );

        rent.setNotes(
                request.getNotes()
        );

        if (amountPaid > 0) {
            rent.setPaymentDate(LocalDate.now());
        }

        rent.setCreatedAt(LocalDateTime.now());
        rent.setUpdatedAt(LocalDateTime.now());

        monthlyRentRepository.save(rent);

        return convertToResponse(rent);
    }


    // =========================================================
    // OWNER - VIEW ALL MONTHLY RENTS
    // =========================================================

    public List<MonthlyRentResponse> getOwnerMonthlyRents(
            Authentication authentication
    ) {

        User owner = getLoggedInUser(authentication);

        List<MonthlyRent> rents =
                monthlyRentRepository.findByPg_Owner(owner);

        List<MonthlyRentResponse> response =
                new ArrayList<>();

        for (MonthlyRent rent : rents) {

            updateOverdueStatus(rent);

            response.add(
                    convertToResponse(rent)
            );
        }

        return response;
    }


    // =========================================================
    // CUSTOMER - VIEW MY MONTHLY RENTS
    // =========================================================

    public List<MonthlyRentResponse> getCustomerMonthlyRents(
            Authentication authentication
    ) {

        User customer = getLoggedInUser(authentication);

        List<MonthlyRent> rents =
                monthlyRentRepository.findByCustomer(customer);

        List<MonthlyRentResponse> response =
                new ArrayList<>();

        for (MonthlyRent rent : rents) {

            updateOverdueStatus(rent);

            response.add(
                    convertToResponse(rent)
            );
        }

        return response;
    }


    // =========================================================
    // GET SINGLE MONTHLY RENT
    // =========================================================

    public MonthlyRentResponse getMonthlyRentById(
            Long rentId,
            Authentication authentication
    ) {

        User user = getLoggedInUser(authentication);

        MonthlyRent rent =
                monthlyRentRepository
                        .findById(rentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Monthly rent not found"
                                )
                        );

        // Owner can view his PG's rent
        boolean isOwner =
                rent.getPg()
                        .getOwner()
                        .getId()
                        .equals(user.getId());

        // Customer can view his own rent
        boolean isCustomer =
                rent.getCustomer()
                        .getId()
                        .equals(user.getId());

        if (!isOwner && !isCustomer) {

            throw new RuntimeException(
                    "You are not authorized to view this rent"
            );
        }

        updateOverdueStatus(rent);

        return convertToResponse(rent);
    }


    // =========================================================
    // OWNER - UPDATE MONTHLY PAYMENT
    // =========================================================

    public MonthlyRentResponse updateMonthlyPayment(
            Long rentId,
            MonthlyRentRequest request,
            Authentication authentication
    ) {

        User owner = getLoggedInUser(authentication);

        MonthlyRent rent =
                monthlyRentRepository
                        .findById(rentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Monthly rent not found"
                                )
                        );

        // Ensure owner owns this PG
        if (!rent.getPg()
                .getOwner()
                .getId()
                .equals(owner.getId())) {

            throw new RuntimeException(
                    "You are not authorized to update this rent"
            );
        }

        Double rentAmount =
                request.getRentAmount() != null
                        ? request.getRentAmount()
                        : rent.getRentAmount();

        Double amountPaid =
                request.getAmountPaid() != null
                        ? request.getAmountPaid()
                        : rent.getAmountPaid();

        if (rentAmount < 0) {
            throw new RuntimeException(
                    "Rent amount cannot be negative"
            );
        }

        if (amountPaid < 0) {
            throw new RuntimeException(
                    "Amount paid cannot be negative"
            );
        }

        if (amountPaid > rentAmount) {
            throw new RuntimeException(
                    "Amount paid cannot be greater than rent amount"
            );
        }

        rent.setRentAmount(rentAmount);
        rent.setAmountPaid(amountPaid);

        if (request.getPaymentMethod() != null) {
            rent.setPaymentMethod(
                    request.getPaymentMethod()
            );
        }

        if (request.getTransactionId() != null) {
            rent.setTransactionId(
                    request.getTransactionId()
            );
        }

        if (request.getNotes() != null) {
            rent.setNotes(
                    request.getNotes()
            );
        }

        if (amountPaid > 0) {
            rent.setPaymentDate(LocalDate.now());
        } else {
            rent.setPaymentDate(null);
        }

        rent.setStatus(
                calculateStatus(
                        rentAmount,
                        amountPaid,
                        rent.getDueDate()
                )
        );

        rent.setUpdatedAt(
                LocalDateTime.now()
        );

        monthlyRentRepository.save(rent);

        return convertToResponse(rent);
    }


    // =========================================================
    // OWNER - DELETE MONTHLY RENT
    // =========================================================

    public String deleteMonthlyRent(
            Long rentId,
            Authentication authentication
    ) {

        User owner = getLoggedInUser(authentication);

        MonthlyRent rent =
                monthlyRentRepository
                        .findById(rentId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Monthly rent not found"
                                )
                        );

        if (!rent.getPg()
                .getOwner()
                .getId()
                .equals(owner.getId())) {

            throw new RuntimeException(
                    "You are not authorized to delete this rent"
            );
        }

        monthlyRentRepository.delete(rent);

        return "Monthly rent deleted successfully";
    }


    // =========================================================
    // CALCULATE STATUS
    // =========================================================

    private MonthlyRentStatus calculateStatus(
            Double rentAmount,
            Double amountPaid,
            LocalDate dueDate
    ) {

        if (amountPaid >= rentAmount) {

            return MonthlyRentStatus.PAID;
        }

        if (amountPaid > 0) {

            if (dueDate != null &&
                    LocalDate.now().isAfter(dueDate)) {

                return MonthlyRentStatus.OVERDUE;
            }

            return MonthlyRentStatus.PARTIAL;
        }

        if (dueDate != null &&
                LocalDate.now().isAfter(dueDate)) {

            return MonthlyRentStatus.OVERDUE;
        }

        return MonthlyRentStatus.PENDING;
    }


    // =========================================================
    // UPDATE OVERDUE STATUS
    // =========================================================

    private void updateOverdueStatus(
            MonthlyRent rent
    ) {

        if (rent.getStatus() == MonthlyRentStatus.PAID) {
            return;
        }

        MonthlyRentStatus newStatus =
                calculateStatus(
                        rent.getRentAmount(),
                        rent.getAmountPaid(),
                        rent.getDueDate()
                );

        if (rent.getStatus() != newStatus) {

            rent.setStatus(newStatus);
            rent.setUpdatedAt(LocalDateTime.now());

            monthlyRentRepository.save(rent);
        }
    }


    // =========================================================
    // GET LOGGED-IN USER
    // =========================================================

    private User getLoggedInUser(
            Authentication authentication
    ) {

        String email = authentication.getName();

        return userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"
                        )
                );
    }


    // =========================================================
    // ENTITY → RESPONSE
    // =========================================================

    private MonthlyRentResponse convertToResponse(
            MonthlyRent rent
    ) {

        Double remainingAmount =
                rent.getRentAmount()
                        - rent.getAmountPaid();

        return new MonthlyRentResponse(

                rent.getId(),

                rent.getCustomer().getId(),

                rent.getCustomer().getFullName(),

                rent.getCustomer().getEmail(),

                rent.getCustomer().getPhoneNumber(),

                rent.getPg().getId(),

                rent.getPg().getName(),

                rent.getRoom().getId(),

                rent.getRoom().getRoomNumber(),

                rent.getMonth(),

                rent.getDueDate(),

                rent.getRentAmount(),

                rent.getAmountPaid(),

                remainingAmount,

                rent.getStatus(),

                rent.getPaymentDate(),

                rent.getPaymentMethod(),

                rent.getTransactionId(),

                rent.getNotes(),

                rent.getCreatedAt(),

                rent.getUpdatedAt()
        );
    }
}