package edu.qou.employee.directory.api.department.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Request DTO for creating or updating a department
 * Using record for immutability and reduced boilerplate
 */
public record DepartmentRequest(
        @NotBlank(message = "Department name is required")
        @Size(max = 100, message = "Department name cannot exceed 100 characters")
        String deptName,

        @Size(max = 100, message = "Location cannot exceed 100 characters")
        String location,

        /**
         * Optional: ID of the user to assign as department manager
         */
        Long managerId
) {}
