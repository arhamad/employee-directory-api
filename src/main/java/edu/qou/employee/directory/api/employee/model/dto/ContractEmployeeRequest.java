package edu.qou.employee.directory.api.employee.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Request DTO for creating or updating a contract employee
 * Using record for immutability and reduced boilerplate
 */
public record ContractEmployeeRequest(
        @NotBlank(message = "First name is required")
        @Size(max = 50, message = "First name cannot exceed 50 characters")
        String firstName,

        @NotBlank(message = "Last name is required")
        @Size(max = 50, message = "Last name cannot exceed 50 characters")
        String lastName,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        @Size(max = 100, message = "Email cannot exceed 100 characters")
        String email,

        @Pattern(regexp = "^[0-9\\-+()\\s]*$", message = "Invalid phone format")
        @Size(max = 20, message = "Phone cannot exceed 20 characters")
        String phone,

        @NotNull(message = "Hire date is required")
        @PastOrPresent(message = "Hire date cannot be in the future")
        LocalDate hireDate,

        @NotNull(message = "Department ID is required")
        Long deptId,

        @Positive(message = "Hourly rate must be positive")
        BigDecimal hourlyRate,

        @NotNull(message = "Contract start date is required")
        LocalDate contractStart,

        @NotNull(message = "Contract end date is required")
        @Future(message = "Contract end date must be in the future")
        LocalDate contractEnd,

        @Size(max = 100, message = "Agency name cannot exceed 100 characters")
        String agencyName
) {}
