package edu.qou.employee.directory.api.common.exception;

/**
 * Exception thrown when an invalid operation is attempted
 * Maps to HTTP 400 BAD REQUEST
 */
public class InvalidOperationException extends RuntimeException {

    public InvalidOperationException(String message) {
        super(message);
    }

    public InvalidOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}
