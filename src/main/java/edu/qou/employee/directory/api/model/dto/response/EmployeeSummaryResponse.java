package edu.qou.employee.directory.api.model.dto.response;

import edu.qou.employee.directory.api.model.enums.EmployeeType;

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
