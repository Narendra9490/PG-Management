package com.pgplatform.backend.monthlyrent.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.pgplatform.backend.common.dto.ApiResponse;
import com.pgplatform.backend.common.util.ApiResponseUtil;
import com.pgplatform.backend.monthlyrent.dto.MonthlyRentRequest;
import com.pgplatform.backend.monthlyrent.service.MonthlyRentService;

@RestController
@RequestMapping("/api")
public class MonthlyRentController {

    @Autowired
    private MonthlyRentService monthlyRentService;


    // =========================================================
    // OWNER APIs
    // =========================================================

    // Create monthly rent
    @PostMapping("/owner/monthly-rents")
    public ApiResponse createMonthlyRent(
            @RequestBody MonthlyRentRequest request,
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Monthly rent created successfully.",
                monthlyRentService.createMonthlyRent(
                        request,
                        authentication
                )
        );
    }


    // View all monthly rents of owner's PGs
    @GetMapping("/owner/monthly-rents")
    public ApiResponse getOwnerMonthlyRents(
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Owner monthly rent records fetched successfully.",
                monthlyRentService.getOwnerMonthlyRents(
                        authentication
                )
        );
    }


    // View single monthly rent
    @GetMapping("/owner/monthly-rents/{rentId}")
    public ApiResponse getOwnerMonthlyRentById(
            @PathVariable Long rentId,
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Monthly rent details fetched successfully.",
                monthlyRentService.getMonthlyRentById(
                        rentId,
                        authentication
                )
        );
    }


    // Owner edits customer's monthly paid amount
    @PutMapping("/owner/monthly-rents/{rentId}")
    public ApiResponse updateMonthlyPayment(
            @PathVariable Long rentId,
            @RequestBody MonthlyRentRequest request,
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Monthly payment updated successfully.",
                monthlyRentService.updateMonthlyPayment(
                        rentId,
                        request,
                        authentication
                )
        );
    }


    // Delete monthly rent record
    @DeleteMapping("/owner/monthly-rents/{rentId}")
    public ApiResponse deleteMonthlyRent(
            @PathVariable Long rentId,
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Monthly rent deleted successfully.",
                monthlyRentService.deleteMonthlyRent(
                        rentId,
                        authentication
                )
        );
    }


    // =========================================================
    // CUSTOMER APIs
    // =========================================================

    // Customer sees own monthly rent records
    @GetMapping("/customer/monthly-rents")
    public ApiResponse getCustomerMonthlyRents(
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Monthly rent history fetched successfully.",
                monthlyRentService.getCustomerMonthlyRents(
                        authentication
                )
        );
    }


    // Customer sees one monthly rent
    @GetMapping("/customer/monthly-rents/{rentId}")
    public ApiResponse getCustomerMonthlyRentById(
            @PathVariable Long rentId,
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Monthly rent details fetched successfully.",
                monthlyRentService.getMonthlyRentById(
                        rentId,
                        authentication
                )
        );
    }
}