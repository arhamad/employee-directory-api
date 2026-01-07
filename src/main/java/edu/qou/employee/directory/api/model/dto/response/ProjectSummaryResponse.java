package edu.qou.employee.directory.api.model.dto.response;

import edu.qou.employee.directory.api.model.enums.ProjectStatus;

/**
 * Summary response DTO for project (minimal fields for list views)
 * Using record for immutability and reduced boilerplate
 */
public record ProjectSummaryResponse(
        Long projectId,
        String projectName,
        ProjectStatus status,
        Integer employeeCount
) {}
