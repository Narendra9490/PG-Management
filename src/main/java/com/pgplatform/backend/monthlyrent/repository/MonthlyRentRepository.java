package com.pgplatform.backend.monthlyrent.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pgplatform.backend.auth.entity.User;
import com.pgplatform.backend.monthlyrent.entity.MonthlyRent;
import com.pgplatform.backend.monthlyrent.enums.MonthlyRentStatus;
import com.pgplatform.backend.pg.entity.PG;
import com.pgplatform.backend.room.entity.Room;

public interface MonthlyRentRepository
        extends JpaRepository<MonthlyRent, Long> {

    // All monthly rent records of a customer
    List<MonthlyRent> findByCustomer(User customer);

    // All monthly rent records for an owner
    List<MonthlyRent> findByPg_Owner(User owner);

    // Monthly rent records for a particular PG
    List<MonthlyRent> findByPg(PG pg);

    // Monthly rent records for a particular room
    List<MonthlyRent> findByRoom(Room room);

    // Find a customer's rent for a particular month
    Optional<MonthlyRent> findByCustomerAndMonth(
            User customer,
            LocalDate month
    );

    // Find a particular customer's rent for a particular PG/month
    Optional<MonthlyRent> findByCustomerAndPgAndMonth(
            User customer,
            PG pg,
            LocalDate month
    );

    // Owner filtering by status
    List<MonthlyRent> findByPg_OwnerAndStatus(
            User owner,
            MonthlyRentStatus status
    );

    // Find records by month
    List<MonthlyRent> findByMonth(LocalDate month);

    // Find overdue/pending records
    List<MonthlyRent> findByStatus(MonthlyRentStatus status);
    
    List<MonthlyRent> findByStatusIn(
            List<MonthlyRentStatus> statuses
    );

    // Prevent duplicate rent record for same customer, room and month
    Optional<MonthlyRent> findByCustomerAndRoomAndMonth(
            User customer,
            Room room,
            LocalDate month
    );
}