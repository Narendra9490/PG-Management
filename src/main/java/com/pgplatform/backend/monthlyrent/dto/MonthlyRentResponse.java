package com.pgplatform.backend.monthlyrent.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.pgplatform.backend.monthlyrent.enums.MonthlyRentStatus;

public class MonthlyRentResponse {

    private Long id;

    private Long customerId;

    private String customerName;

    private String customerEmail;

    private String customerMobile;

    private Long pgId;

    private String pgName;

    private Long roomId;

    private String roomNumber;

    private LocalDate month;

    private LocalDate dueDate;

    private Double rentAmount;

    private Double amountPaid;

    private Double remainingAmount;

    private MonthlyRentStatus status;

    private LocalDate paymentDate;

    private String paymentMethod;

    private String transactionId;

    private String notes;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public MonthlyRentResponse() {
    }

    public MonthlyRentResponse(
            Long id,
            Long customerId,
            String customerName,
            String customerEmail,
            String customerMobile,
            Long pgId,
            String pgName,
            Long roomId,
            String roomNumber,
            LocalDate month,
            LocalDate dueDate,
            Double rentAmount,
            Double amountPaid,
            Double remainingAmount,
            MonthlyRentStatus status,
            LocalDate paymentDate,
            String paymentMethod,
            String transactionId,
            String notes,
            LocalDateTime createdAt,
            LocalDateTime updatedAt
    ) {
        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerMobile = customerMobile;
        this.pgId = pgId;
        this.pgName = pgName;
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.month = month;
        this.dueDate = dueDate;
        this.rentAmount = rentAmount;
        this.amountPaid = amountPaid;
        this.remainingAmount = remainingAmount;
        this.status = status;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
        this.notes = notes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public Long getPgId() {
        return pgId;
    }

    public String getPgName() {
        return pgName;
    }

    public Long getRoomId() {
        return roomId;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public LocalDate getMonth() {
        return month;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public Double getRentAmount() {
        return rentAmount;
    }

    public Double getAmountPaid() {
        return amountPaid;
    }

    public Double getRemainingAmount() {
        return remainingAmount;
    }

    public MonthlyRentStatus getStatus() {
        return status;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getNotes() {
        return notes;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}