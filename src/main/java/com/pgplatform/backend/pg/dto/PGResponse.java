package com.pgplatform.backend.pg.dto;

public class PGResponse {

    private Long id;
    private String name;
    private String address;
    private String city;
    private String description;
    private Double monthlyRent;
    private Integer totalRooms;
    private Integer availableBeds;
    private Boolean active;

    public PGResponse() {
    }

    public PGResponse(
            Long id,
            String name,
            String address,
            String city,
            String description,
            Double monthlyRent,
            Integer totalRooms,
            Integer availableBeds,
            Boolean active
    ) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.city = city;
        this.description = description;
        this.monthlyRent = monthlyRent;
        this.totalRooms = totalRooms;
        this.availableBeds = availableBeds;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(Double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    public Integer getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Integer getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(Integer availableBeds) {
        this.availableBeds = availableBeds;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}