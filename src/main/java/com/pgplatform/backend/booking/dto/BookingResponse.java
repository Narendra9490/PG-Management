package com.pgplatform.backend.booking.dto;

import java.time.LocalDateTime;

import com.pgplatform.backend.booking.enums.BookingStatus;

public class BookingResponse {

    private Long bookingId;

    private String pgName;

    private String roomNumber;

    private BookingStatus status;

    private LocalDateTime bookingDate;

    public BookingResponse() {
    }

    public BookingResponse(Long bookingId,
                           String pgName,
                           String roomNumber,
                           BookingStatus status,
                           LocalDateTime bookingDate) {

        this.bookingId = bookingId;
        this.pgName = pgName;
        this.roomNumber = roomNumber;
        this.status = status;
        this.bookingDate = bookingDate;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getPgName() {
        return pgName;
    }

    public void setPgName(String pgName) {
        this.pgName = pgName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }
}