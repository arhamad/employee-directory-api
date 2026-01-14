package edu.qou.employee.directory.api.project.model.entity;

import edu.qou.employee.directory.api.common.model.BaseEntity;
import edu.qou.employee.directory.api.employee.model.entity.Employee;
import edu.qou.employee.directory.api.project.model.composite.EmployeeProjectId;
import jakarta.persistence.*;
import org.hibernate.type.YesNoConverter;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDate;

/**
 * EmployeeProject entity (Junction Table)
 * Represents M:N relationship between Employee and Project
 * <p>
 * Best Practice: Uses @EmbeddedId with @MapsId for composite primary key
 * This provides better type safety and encapsulation than @IdClass
 */

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity(name = "EmployeeProject")
@Table(name = "employee_projects")
public class EmployeeProject extends BaseEntity {

    /**
     * Composite primary key (empId + projectId)
     * Using @EmbeddedId for better encapsulation
     */
    @EmbeddedId
    private EmployeeProjectId id;

    /**
     * Reference to Employee entity
     * @MapsId maps this relationship to the empId field in the composite key
     */
    @MapsId("empId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_id", nullable = false)
    private Employee employee;

    /**
     * Reference to Project entity
     * @MapsId maps this relationship to the projectId field in the composite key
     */
    @MapsId("projectId")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(name = "assignment_date")
    @PastOrPresent(message = "Assignment date cannot be in the future")
    private LocalDate assignmentDate;

    @Column(name = "role", length = 50)
    @Size(max = 50, message = "Role cannot exceed 50 characters")
    private String role;

    @Column(name = "hours_allocated")
    @PositiveOrZero(message = "Hours allocated cannot be negative")
    private Integer hoursAllocated;

    /**
     * Is this employee the project lead?
     * Best Practice: Use Boolean with Hibernate's YesNoConverter
     * Database stores CHAR(1) 'Y'/'N', entity uses Boolean for natural Java usage
     */
    @Convert(converter = YesNoConverter.class)
    @Column(name = "is_lead", length = 1)
    private Boolean isLead;

    /**
     * JPA lifecycle callback: Set defaults before persisting
     */
    @PrePersist
    public void prePersist() {
        if (assignmentDate == null) {
            assignmentDate = LocalDate.now();
        }
        if (isLead == null) {
            isLead = false;
        }
    }
}
