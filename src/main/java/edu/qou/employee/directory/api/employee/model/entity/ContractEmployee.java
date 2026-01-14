package edu.qou.employee.directory.api.employee.model.entity;

import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;
import jakarta.persistence.*;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Contract Employee entity (Subclass)
 * Extends Employee using JOINED inheritance strategy
 * <p>
 * Discriminator value: "CT"
 * Separate table: contract_employee (joined with employees via emp_id)
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("CT")
@PrimaryKeyJoinColumn(name = "emp_id")
@Entity(name = "ContractEmployee")
@Table(name = "contract_employee")
public class ContractEmployee extends Employee {

    @Column(name = "hourly_rate", precision = 8, scale = 2)
    @Positive(message = "Hourly rate must be positive")
    private BigDecimal hourlyRate;

    @Column(name = "contract_start")
    @NotNull(message = "Contract start date is required")
    private LocalDate contractStart;

    @Column(name = "contract_end")
    @NotNull(message = "Contract end date is required")
    @Future(message = "Contract end date must be in the future")
    private LocalDate contractEnd;

    @Column(name = "agency_name", length = 100)
    @Size(max = 100, message = "Agency name cannot exceed 100 characters")
    private String agencyName;

    /**
     * Implementation of abstract method from Employee superclass
     *
     * @return CONTRACT employee type
     */
    @Override
    public EmployeeType getEmployeeTypeEnum() {
        return EmployeeType.CONTRACT;
    }

    /**
     * Custom validation: Contract end date must be after start date
     *
     * @return true if valid, false otherwise
     */
    @AssertTrue(message = "Contract end date must be after start date")
    private boolean isContractPeriodValid() {
        if (contractStart == null || contractEnd == null) {
            return true; // Let @NotNull handle null validation
        }
        return contractEnd.isAfter(contractStart);
    }
}
