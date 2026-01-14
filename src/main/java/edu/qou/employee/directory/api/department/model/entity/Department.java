package edu.qou.employee.directory.api.department.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import edu.qou.employee.directory.api.auth.model.entity.User;
import edu.qou.employee.directory.api.common.model.BaseEntity;
import edu.qou.employee.directory.api.employee.model.entity.Employee;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Department entity
 * Represents organizational departments with bidirectional relationship to employees
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity(name = "Department")
@Table(name = "departments")
public class Department extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "dept_seq")
    @SequenceGenerator(name = "dept_seq", sequenceName = "seq_dept", allocationSize = 1)
    @Column(name = "dept_id")
    private Long deptId;

    @Column(name = "dept_name", nullable = false, unique = true, length = 100)
    @NotBlank(message = "Department name is required")
    @Size(max = 100, message = "Department name cannot exceed 100 characters")
    private String deptName;

    @Column(name = "location", length = 100)
    @Size(max = 100, message = "Location cannot exceed 100 characters")
    private String location;

    /**
     * Department manager (optional)
     * Many departments can have different managers (or none)
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private User manager;

    /**
     * DENORMALIZED field maintained by database trigger
     * Marked as insertable=false, updatable=false (read-only in JPA)
     */
    @Column(name = "employee_count", insertable = false, updatable = false)
    private Integer employeeCount;

    /**
     * Bidirectional relationship with Employee
     * JsonIgnore prevents circular serialization
     */
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private Set<Employee> employees = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return Objects.equals(deptId, that.deptId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(deptId);
    }
}
