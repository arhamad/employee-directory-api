package edu.qou.employee.directory.api.model.dto.response;

import java.time.LocalDate;

/**
 * Response DTO for department with full details
 * Includes denormalized employee count
 * Using record for immutability and reduced boilerplate
 */
public record DepartmentResponse(
        Long deptId,
        String deptName,
        String location,
        Integer employeeCount,
        LocalDate createdDate
) {}
