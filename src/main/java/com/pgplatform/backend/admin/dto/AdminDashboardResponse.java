package com.pgplatform.backend.admin.dto;

public class AdminDashboardResponse {

    private Long totalUsers;
    private Long totalOwners;
    private Long totalCustomers;
    private Long totalPGs;
    private Long totalRooms;
    private Long totalBookings;

    public AdminDashboardResponse() {
    }

    public AdminDashboardResponse(
            Long totalUsers,
            Long totalOwners,
            Long totalCustomers,
            Long totalPGs,
            Long totalRooms,
            Long totalBookings) {

        this.totalUsers = totalUsers;
        this.totalOwners = totalOwners;
        this.totalCustomers = totalCustomers;
        this.totalPGs = totalPGs;
        this.totalRooms = totalRooms;
        this.totalBookings = totalBookings;
    }

    public Long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(Long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public Long getTotalOwners() {
        return totalOwners;
    }

    public void setTotalOwners(Long totalOwners) {
        this.totalOwners = totalOwners;
    }

    public Long getTotalCustomers() {
        return totalCustomers;
    }

    public void setTotalCustomers(Long totalCustomers) {
        this.totalCustomers = totalCustomers;
    }

    public Long getTotalPGs() {
        return totalPGs;
    }

    public void setTotalPGs(Long totalPGs) {
        this.totalPGs = totalPGs;
    }

    public Long getTotalRooms() {
        return totalRooms;
    }

    public void setTotalRooms(Long totalRooms) {
        this.totalRooms = totalRooms;
    }

    public Long getTotalBookings() {
        return totalBookings;
    }

    public void setTotalBookings(Long totalBookings) {
        this.totalBookings = totalBookings;
    }
}