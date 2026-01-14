package edu.qou.employee.directory.api.project.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Request DTO for assigning an employee to a project or updating assignment
 * Using record for immutability and reduced boilerplate
 */
public record EmployeeProjectAssignmentRequest(
        @NotNull(message = "Employee ID is required")
        Long empId,

        @NotNull(message = "Project ID is required")
        Long projectId,

        @PastOrPresent(message = "Assignment date cannot be in the future")
        LocalDate assignmentDate,

        @Size(max = 50, message = "Role cannot exceed 50 characters")
        String role,

        @PositiveOrZero(message = "Hours allocated cannot be negative")
        Integer hoursAllocated,

        Boolean isLead
) {}
