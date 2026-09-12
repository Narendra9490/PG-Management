package com.pgplatform.backend.common.util;

import java.time.LocalDateTime;

import com.pgplatform.backend.common.dto.ApiResponse;

public class ApiResponseUtil {

    private ApiResponseUtil() {
    }

    public static ApiResponse success(
            String message,
            Object data
    ) {

        return new ApiResponse(
                true,
                message,
                data,
                LocalDateTime.now()
        );

    }

    public static ApiResponse success(
            String message
    ) {

        return new ApiResponse(
                true,
                message,
                null,
                LocalDateTime.now()
        );

    }

    public static ApiResponse failure(
            String message
    ) {

        return new ApiResponse(
                false,
                message,
                null,
                LocalDateTime.now()
        );

    }

}