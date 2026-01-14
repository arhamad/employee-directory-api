package edu.qou.employee.directory.api.employee.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import edu.qou.employee.directory.api.common.model.BaseEntity;
import edu.qou.employee.directory.api.department.model.entity.Department;
import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;
import edu.qou.employee.directory.api.project.model.entity.EmployeeProject;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Employee entity (Abstract Superclass)
 * Uses JOINED inheritance strategy with FullTimeEmployee and ContractEmployee subclasses
 * <p>
 * Discriminator column: employee_type (FT or CT)
 * Denormalized fields: employee_type, department_name, project_count (read-only in JPA)
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "employee_type", discriminatorType = DiscriminatorType.STRING, length = 2)
@Entity(name = "Employee")
@Table(name = "employees")
public abstract class Employee extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
    @SequenceGenerator(name = "emp_seq", sequenceName = "seq_emp", allocationSize = 1)
    @Column(name = "emp_id")
    private Long empId;

    @Column(name = "first_name", nullable = false, length = 50)
    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "First name cannot exceed 50 characters")
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 50)
    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name cannot exceed 50 characters")
    private String lastName;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email cannot exceed 100 characters")
    private String email;

    @Column(name = "phone", length = 20)
    @Pattern(regexp = "^[0-9\\-+()\\s]*$", message = "Invalid phone format")
    @Size(max = 20, message = "Phone cannot exceed 20 characters")
    private String phone;

    @Column(name = "hire_date", nullable = false)
    @NotNull(message = "Hire date is required")
    @PastOrPresent(message = "Hire date cannot be in the future")
    private LocalDate hireDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "dept_id", nullable = false)
    @NotNull(message = "Department is required")
    private Department department;

    /**
     * DENORMALIZED field: Discriminator value (FT or CT)
     * Managed by JPA, marked as read-only
     */
    @Column(name = "employee_type", insertable = false, updatable = false, length = 2)
    private String employeeType;

    /**
     * DENORMALIZED field: Cached department name
     * Maintained by database trigger, read-only in JPA
     */
    @Column(name = "department_name", insertable = false, updatable = false, length = 100)
    private String departmentName;

    /**
     * DENORMALIZED field: Count of projects assigned to this employee
     * Maintained by database trigger, read-only in JPA
     */
    @Column(name = "project_count", insertable = false, updatable = false)
    private Integer projectCount;

    /**
     * Bidirectional relationship with EmployeeProject
     */
    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private Set<EmployeeProject> employeeProjects = new HashSet<>();

    /**
     * Abstract method to get the employee type enum
     * Must be implemented by subclasses
     *
     * @return EmployeeType enum (FULL_TIME or CONTRACT)
     */
    public abstract EmployeeType getEmployeeTypeEnum();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return Objects.equals(empId, employee.empId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(empId);
    }
}
