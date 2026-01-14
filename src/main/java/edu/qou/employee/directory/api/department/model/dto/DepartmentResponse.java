package edu.qou.employee.directory.api.department.model.dto;

import java.time.LocalDate;

/**
 * Response DTO for department with full details
 * Includes denormalized employee count and manager information
 * Using record for immutability and reduced boilerplate
 */
public record DepartmentResponse(
        Long deptId,
        String deptName,
        String location,
        ManagerSummaryResponse manager,
        Integer employeeCount,
        LocalDate createdDate
) {}
