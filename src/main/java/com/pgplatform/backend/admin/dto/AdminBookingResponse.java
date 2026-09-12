package com.pgplatform.backend.admin.dto;

public class AdminBookingResponse {

    private Long bookingId;
    private String customerName;
    private String pgName;
    private String ownerName;
    private String bookingStatus;

    public AdminBookingResponse() {
    }

    public AdminBookingResponse(
            Long bookingId,
            String customerName,
            String pgName,
            String ownerName,
            String bookingStatus
    ) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.pgName = pgName;
        this.ownerName = ownerName;
        this.bookingStatus = bookingStatus;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getPgName() {
        return pgName;
    }

    public void setPgName(String pgName) {
        this.pgName = pgName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }
}