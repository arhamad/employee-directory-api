package edu.qou.employee.directory.api.project.model.dto;

import edu.qou.employee.directory.api.project.model.enums.ProjectStatus;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Response DTO for project with full details
 * Includes denormalized employee count
 * Using record for immutability and reduced boilerplate
 */
public record ProjectResponse(
        Long projectId,
        String projectName,
        String description,
        LocalDate startDate,
        BigDecimal budget,
        ProjectStatus status,
        Integer employeeCount
) {}
