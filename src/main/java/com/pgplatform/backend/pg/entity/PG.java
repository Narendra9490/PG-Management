package com.pgplatform.backend.pg.entity;
import com.pgplatform.backend.auth.entity.User;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;


import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name="pgs")
public class PG {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;


    private String name;


    private String address;


    private String city;


    private String description;


    private Double monthlyRent;


    private Integer totalRooms;


    private Integer availableBeds;


    private boolean active;


    private LocalDateTime createdAt;



    public Long getId() {
        return id;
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


    public boolean isActive() {
        return active;
    }


    public void setActive(boolean active) {
        this.active = active;
    }


    public LocalDateTime getCreatedAt() {
        return createdAt;
    }


    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }
}