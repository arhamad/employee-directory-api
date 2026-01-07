package edu.qou.employee.directory.api.model.dto.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Response DTO for contract employee
 * Extends EmployeeResponse with contract-specific fields
 */
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class ContractEmployeeResponse extends EmployeeResponse {

    private BigDecimal hourlyRate;
    private LocalDate contractStart;
    private LocalDate contractEnd;
    private String agencyName;
}
