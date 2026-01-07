package edu.qou.employee.directory.api.model.dto.response;

import java.time.LocalDate;

/**
 * Response DTO for employee-project assignment
 * Entity uses Boolean with Hibernate's YesNoConverter, DTO also uses Boolean
 * Using record for immutability and reduced boilerplate
 */
public record EmployeeProjectResponse(
        Long empId,
        String employeeName,
        Long projectId,
        String projectName,
        LocalDate assignmentDate,
        String role,
        Integer hoursAllocated,
        Boolean isLead
) {}
