package com.pgplatform.backend.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.admin.dto.AdminBookingResponse;
import com.pgplatform.backend.admin.dto.AdminDashboardResponse;
import com.pgplatform.backend.admin.dto.AdminPaymentResponse;
import com.pgplatform.backend.admin.dto.AdminUserResponse;
import com.pgplatform.backend.admin.service.AdminService;
import com.pgplatform.backend.pg.dto.PGResponse;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @GetMapping("/dashboard")
    public AdminDashboardResponse getDashboard() {

        return adminService.getDashboard();

    }
    @GetMapping("/users")
    public List<AdminUserResponse> getAllUsers() {

        return adminService.getAllUsers();

    }
    @DeleteMapping("/users/{userId}")
    public String deleteUser(
            @PathVariable Long userId,
            Authentication authentication
    ) {

        return adminService.deleteUser(
                userId,
                authentication
        );

    }
    @GetMapping("/pgs")
    public List<PGResponse> getAllPGs() {

        return adminService.getAllPGs();

    }
    @PutMapping("/pgs/{pgId}/deactivate")
    public String deactivatePG(
            @PathVariable Long pgId
    ) {

        return adminService.deactivatePG(pgId);

    }
    @GetMapping("/bookings")
    public List<AdminBookingResponse> getAllBookings() {

        return adminService.getAllBookings();

    }
    @GetMapping("/payments")
    public List<AdminPaymentResponse> getAllPayments() {

        return adminService.getAllPayments();

    }

}