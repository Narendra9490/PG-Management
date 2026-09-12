package com.pgplatform.backend.dashboard.dto;

public class DashboardResponse {

    private Integer totalPGs;
    private Integer totalRooms;
    private Integer totalAvailableBeds;
    private Integer pendingBookings;
    private Integer approvedBookings;
    private Integer rejectedBookings;

    public DashboardResponse() {
    }

    public DashboardResponse(
            Integer totalPGs,
            Integer totalRooms,
            Integer totalAvailableBeds,
            Integer pendingBookings,
            Integer approvedBookings,
            Integer rejectedBookings
    ) {
        this.totalPGs = totalPGs;
        this.totalRooms = totalRooms;
        this.totalAvailableBeds = totalAvailableBeds;
        this.pendingBookings = pendingBookings;
        this.approvedBookings = approvedBookings;
        this.rejectedBookings = rejectedBookings;
    }

    public Integer getTotalPGs() {
        return totalPGs;
    }

    public void setTotalPGs(Integer totalPGs) {
        this.totalPGs = totalPGs;
    }

    public Integer getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Integer totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Integer getTotalAvailableBeds() {
        return totalAvailableBeds;
    }

    public void setTotalAvailableBeds(Integer totalAvailableBeds) {
        this.totalAvailableBeds = totalAvailableBeds;
    }

    public Integer getPendingBookings() {
        return pendingBookings;
    }

    public void setPendingBookings(Integer pendingBookings) {
        this.pendingBookings = pendingBookings;
    }

    public Integer getApprovedBookings() {
        return approvedBookings;
    }

    public void setApprovedBookings(Integer approvedBookings) {
        this.approvedBookings = approvedBookings;
    }

    public Integer getRejectedBookings() {
        return rejectedBookings;
    }

    public void setRejectedBookings(Integer rejectedBookings) {
        this.rejectedBookings = rejectedBookings;
    }
}