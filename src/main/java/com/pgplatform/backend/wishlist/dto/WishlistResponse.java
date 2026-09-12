package com.pgplatform.backend.wishlist.dto;

public class WishlistResponse {

    private Long wishlistId;
    private Long pgId;
    private String pgName;
    private String city;
    private Double monthlyRent;

    public WishlistResponse() {
    }

    public WishlistResponse(
            Long wishlistId,
            Long pgId,
            String pgName,
            String city,
            Double monthlyRent
    ) {
        this.wishlistId = wishlistId;
        this.pgId = pgId;
        this.pgName = pgName;
        this.city = city;
        this.monthlyRent = monthlyRent;
    }

    public Long getWishlistId() {
        return wishlistId;
    }

    public void setWishlistId(Long wishlistId) {
        this.wishlistId = wishlistId;
    }

    public Long getPgId() {
        return pgId;
    }

    public void setPgId(Long pgId) {
        this.pgId = pgId;
    }

    public String getPgName() {
        return pgName;
    }

    public void setPgName(String pgName) {
        this.pgName = pgName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Double getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(Double monthlyRent) {
        this.monthlyRent = monthlyRent;
    }
}