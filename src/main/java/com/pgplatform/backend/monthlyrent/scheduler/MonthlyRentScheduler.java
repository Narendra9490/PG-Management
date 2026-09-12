package com.pgplatform.backend.monthlyrent.scheduler;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.pgplatform.backend.monthlyrent.entity.MonthlyRent;
import com.pgplatform.backend.monthlyrent.enums.MonthlyRentStatus;
import com.pgplatform.backend.monthlyrent.repository.MonthlyRentRepository;

@Component
public class MonthlyRentScheduler {

    @Autowired
    private MonthlyRentRepository monthlyRentRepository;

    // =========================================================
    // CREATE NEXT MONTH RENT
    // Runs every day at 12:05 AM
    // =========================================================

    @Scheduled(cron = "0 5 0 * * *")
    public void createNextMonthRents() {

        LocalDate today = LocalDate.now();

        LocalDate currentMonth =
                today.withDayOfMonth(1);

        LocalDate nextMonth =
                currentMonth.plusMonths(1);

        List<MonthlyRent> currentMonthRents =
                monthlyRentRepository.findByMonth(currentMonth);

        for (MonthlyRent currentRent : currentMonthRents) {

            createNextMonthRentIfRequired(
                    currentRent,
                    nextMonth
            );
        }
    }

    // =========================================================
    // CREATE NEXT MONTH RENT IF NOT EXISTS
    // =========================================================

    private void createNextMonthRentIfRequired(
            MonthlyRent currentRent,
            LocalDate nextMonth
    ) {

        boolean alreadyExists =
                monthlyRentRepository
                        .findByCustomerAndRoomAndMonth(
                                currentRent.getCustomer(),
                                currentRent.getRoom(),
                                nextMonth
                        )
                        .isPresent();

        if (alreadyExists) {
            return;
        }

        MonthlyRent nextRent =
                new MonthlyRent();

        // -----------------------------------------------------
        // CUSTOMER
        // -----------------------------------------------------

        nextRent.setCustomer(
                currentRent.getCustomer()
        );

        // -----------------------------------------------------
        // PG
        // -----------------------------------------------------

        nextRent.setPg(
                currentRent.getPg()
        );

        // -----------------------------------------------------
        // ROOM
        // -----------------------------------------------------

        nextRent.setRoom(
                currentRent.getRoom()
        );

        // -----------------------------------------------------
        // MONTH
        // -----------------------------------------------------

        nextRent.setMonth(
                nextMonth
        );

        // -----------------------------------------------------
        // DUE DATE
        // -----------------------------------------------------

        /*
         * Keep the same due-day as the previous rent.
         *
         * Example:
         *
         * September due date = September 5
         * October due date    = October 5
         */

        int previousDueDay =
                currentRent.getDueDate()
                        .getDayOfMonth();

        int maximumDay =
                nextMonth
                        .lengthOfMonth();

        int dueDay =
                Math.min(
                        previousDueDay,
                        maximumDay
                );

        nextRent.setDueDate(
                nextMonth.withDayOfMonth(dueDay)
        );

        // -----------------------------------------------------
        // RENT AMOUNT
        // -----------------------------------------------------

        nextRent.setRentAmount(
                currentRent.getRentAmount()
        );

        // -----------------------------------------------------
        // NEW MONTH STARTS WITH ZERO PAYMENT
        // -----------------------------------------------------

        nextRent.setAmountPaid(0.0);

        // -----------------------------------------------------
        // STATUS
        // -----------------------------------------------------

        nextRent.setStatus(
                MonthlyRentStatus.PENDING
        );

        // -----------------------------------------------------
        // PAYMENT DETAILS
        // -----------------------------------------------------

        nextRent.setPaymentDate(null);

        nextRent.setPaymentMethod(null);

        nextRent.setTransactionId(null);

        // -----------------------------------------------------
        // NOTES
        // -----------------------------------------------------

        nextRent.setNotes(
                "Automatically generated monthly rent."
        );

        // -----------------------------------------------------
        // TIMESTAMPS
        // -----------------------------------------------------

        nextRent.setCreatedAt(
                LocalDateTime.now()
        );

        nextRent.setUpdatedAt(
                LocalDateTime.now()
        );

        // -----------------------------------------------------
        // SAVE
        // -----------------------------------------------------

        monthlyRentRepository.save(nextRent);

        System.out.println(
                "Next month rent created successfully for customer ID: "
                + currentRent.getCustomer().getId()
                + " | Month: "
                + nextMonth
        );
    }
}