package edu.qou.employee.directory.api.common.exception;

/**
 * Exception thrown when attempting to create a resource that already exists
 * Maps to HTTP 409 CONFLICT
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }

    public DuplicateResourceException(String message, Throwable cause) {
        super(message, cause);
    }
}
