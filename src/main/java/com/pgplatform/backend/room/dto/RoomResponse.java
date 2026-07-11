package com.pgplatform.backend.room.dto;

public class RoomResponse {

    private Long id;
    private String roomNumber;
    private Integer totalBeds;
    private Integer availableBeds;
    private Double monthlyRent;

    public RoomResponse(
            Long id,
            String roomNumber,
            Integer totalBeds,
            Integer availableBeds,
            Double monthlyRent) {

        this.id = id;
        this.roomNumber = roomNumber;
        this.totalBeds = totalBeds;
        this.availableBeds = availableBeds;
        this.monthlyRent = monthlyRent;
    }

    public Long getId() {
        return id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public Integer getTotalBeds() {
        return totalBeds;
    }

    public Integer getAvailableBeds() {
        return availableBeds;
    }

    public Double getMonthlyRent() {
        return monthlyRent;
    }
}