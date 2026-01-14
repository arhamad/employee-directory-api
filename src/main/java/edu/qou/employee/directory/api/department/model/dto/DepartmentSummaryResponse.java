package edu.qou.employee.directory.api.department.model.dto;

/**
 * Summary response DTO for department (minimal fields for list views)
 * Using record for immutability and reduced boilerplate
 */
public record DepartmentSummaryResponse(
        Long deptId,
        String deptName,
        String location,
        ManagerSummaryResponse manager,
        Integer employeeCount
) {}
