package edu.qou.employee.directory.api.project.model.dto;

import edu.qou.employee.directory.api.project.model.enums.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Request DTO for creating or updating a project
 * Using record for immutability and reduced boilerplate
 */
public record ProjectRequest(
        @NotBlank(message = "Project name is required")
        @Size(max = 100, message = "Project name cannot exceed 100 characters")
        String projectName,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description,

        LocalDate startDate,

        @PositiveOrZero(message = "Budget cannot be negative")
        BigDecimal budget,

        ProjectStatus status
) {}
