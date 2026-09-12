package com.pgplatform.backend.payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pgplatform.backend.common.dto.ApiResponse;
import com.pgplatform.backend.common.util.ApiResponseUtil;
import com.pgplatform.backend.payment.dto.PaymentRequest;
import com.pgplatform.backend.payment.dto.PaymentResponse;
import com.pgplatform.backend.payment.service.PaymentService;

@RestController
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // =========================================================
    // CUSTOMER PAYMENT APIs
    // =========================================================

    // Make Payment
    @PostMapping("/customer/payments")
    public ApiResponse makePayment(
            @RequestBody PaymentRequest request,
            Authentication authentication
    ) {

        PaymentResponse response =
                paymentService.makePayment(
                        request,
                        authentication
                );

        return ApiResponseUtil.success(
                "Payment completed successfully.",
                response
        );
    }

    // Customer Payment History
    @GetMapping("/customer/payments/history")
    public ApiResponse getPaymentHistory(
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Payment history fetched successfully.",
                paymentService.getPaymentHistory(
                        authentication
                )
        );
    }

    // Customer Payment Details
    @GetMapping("/customer/payments/{paymentId}")
    public ApiResponse getPaymentById(
            @PathVariable Long paymentId,
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Payment details fetched successfully.",
                paymentService.getPaymentById(
                        paymentId,
                        authentication
                )
        );
    }

    // =========================================================
    // OWNER PAYMENT APIs
    // =========================================================

    // Owner Payment History
    @GetMapping("/owner/payments")
    public ApiResponse getOwnerPaymentHistory(
            Authentication authentication
    ) {

        return ApiResponseUtil.success(
                "Owner payment history fetched successfully.",
                paymentService.getOwnerPaymentHistory(
                        authentication
                )
        );
    }
}