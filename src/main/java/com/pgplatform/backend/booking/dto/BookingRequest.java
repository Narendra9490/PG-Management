package com.pgplatform.backend.booking.dto;

public class BookingRequest {

    private Long pgId;

    private Long roomId;

    // Getters and Setters

    public Long getPgId() {
        return pgId;
    }

    public void setPgId(Long pgId) {
        this.pgId = pgId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

}