package edu.qou.employee.directory.api.common.exception;

/**
 * Exception thrown when business validation rules are violated
 * Maps to HTTP 400 BAD REQUEST
 */
public class BusinessValidationException extends RuntimeException {

    public BusinessValidationException(String message) {
        super(message);
    }

    public BusinessValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
