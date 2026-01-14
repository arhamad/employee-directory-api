package edu.qou.employee.directory.api.employee.model.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * Response DTO for full-time employee
 * Extends EmployeeResponse with full-time specific fields
 */
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class FullTimeEmployeeResponse extends EmployeeResponse {

    private BigDecimal annualSalary;
    private Integer vacationDays;
    private String benefits;
}
