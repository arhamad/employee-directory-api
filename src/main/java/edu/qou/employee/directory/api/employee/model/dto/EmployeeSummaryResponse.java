package edu.qou.employee.directory.api.employee.model.dto;

import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;

/**
 * Summary response DTO for employee (minimal fields for list views)
 * Using record for immutability and reduced boilerplate
 */
public record EmployeeSummaryResponse(
        Long empId,
        String fullName,
        String email,
        String departmentName,
        EmployeeType employeeType,
        Integer projectCount
) {}
