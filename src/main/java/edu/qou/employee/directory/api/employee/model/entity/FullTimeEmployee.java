package edu.qou.employee.directory.api.employee.model.entity;

import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Full-Time Employee entity (Subclass)
 * Extends Employee using JOINED inheritance strategy
 * <p>
 * Discriminator value: "FT"
 * Separate table: full_time_employee (joined with employees via emp_id)
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("FT")
@PrimaryKeyJoinColumn(name = "emp_id")
@Entity(name = "FullTimeEmployee")
@Table(name = "full_time_employee")
public class FullTimeEmployee extends Employee {

    @Column(name = "annual_salary", precision = 10, scale = 2)
    @Positive(message = "Annual salary must be positive")
    private BigDecimal annualSalary;

    @Column(name = "vacation_days")
    @PositiveOrZero(message = "Vacation days cannot be negative")
    @Max(value = 365, message = "Vacation days cannot exceed 365")
    private Integer vacationDays;

    @Column(name = "benefits", length = 255)
    @Size(max = 255, message = "Benefits description cannot exceed 255 characters")
    private String benefits;

    /**
     * Implementation of abstract method from Employee superclass
     *
     * @return FULL_TIME employee type
     */
    @Override
    public EmployeeType getEmployeeTypeEnum() {
        return EmployeeType.FULL_TIME;
    }
}
