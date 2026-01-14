package edu.qou.employee.directory.api.common.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

/**
 * Standardized error response DTO
 * Returned by GlobalExceptionHandler for all exceptions
 */
@Data
@AllArgsConstructor
@Builder
public class ErrorResponse {

    /**
     * Timestamp when the error occurred
     */
    private LocalDateTime timestamp;

    /**
     * HTTP status code
     */
    private int status;

    /**
     * HTTP status reason phrase
     */
    private String error;

    /**
     * Error message describing what went wrong
     */
    private String message;

    /**
     * Request path that caused the error
     */
    private String path;

    /**
     * Validation errors (field -> error message)
     * Populated for @Valid validation failures
     */
    private Map<String, String> validationErrors;
}
