package edu.qou.employee.directory.api.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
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
@Builder
@Entity(name = "Department")
@Table(name = "departments")
public class Department {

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
     * DENORMALIZED field maintained by database trigger
     * Marked as insertable=false, updatable=false (read-only in JPA)
     */
    @Column(name = "employee_count", insertable = false, updatable = false)
    private Integer employeeCount;

    @Column(name = "created_date")
    @CreationTimestamp
    private LocalDate createdDate;

    /**
     * Bidirectional relationship with Employee
     * JsonIgnore prevents circular serialization
     */
    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    @Builder.Default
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
