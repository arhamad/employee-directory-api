package edu.qou.employee.directory.api.employee.model.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Request DTO for creating or updating a full-time employee
 * Using record for immutability and reduced boilerplate
 */
public record FullTimeEmployeeRequest(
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

        @Positive(message = "Annual salary must be positive")
        BigDecimal annualSalary,

        @PositiveOrZero(message = "Vacation days cannot be negative")
        @Max(value = 365, message = "Vacation days cannot exceed 365")
        Integer vacationDays,

        @Size(max = 255, message = "Benefits description cannot exceed 255 characters")
        String benefits
) {}
