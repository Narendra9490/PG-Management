package com.pgplatform.backend.dashboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.dashboard.dto.DashboardResponse;
import com.pgplatform.backend.dashboard.service.DashboardService;

@RestController
@RequestMapping("/api/owner/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public DashboardResponse getOwnerDashboard(
            Authentication authentication
    ) {

        return dashboardService.getOwnerDashboard(authentication);

    }

}