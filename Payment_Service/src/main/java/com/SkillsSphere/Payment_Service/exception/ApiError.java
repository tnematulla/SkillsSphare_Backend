package com.SkillsSphere.Payment_Service.exception;

import lombok.*;
import java.time.Instant;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiError {
    private int status;
    private String error;
    private String message;
    private Instant timestamp;
    private Map<String, String> validationErrors; // optional, for field errors

    public static ApiError of(int status, String error, String message) {
        return ApiError.builder()
                .status(status)
                .error(error)
                .message(message)
                .timestamp(Instant.now())
                .build();
    }

    public static ApiError withValidation(int status, String error, String message, Map<String, String> fieldErrors) {
        return ApiError.builder()
                .status(status)
                .error(error)
                .message(message)
                .validationErrors(fieldErrors)
                .timestamp(Instant.now())
                .build();
    }
}