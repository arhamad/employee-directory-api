package edu.qou.employee.directory.api.project.model.composite;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * Composite primary key for EmployeeProject entity (Embeddable)
 * Represents the M:N relationship between employees and projects
 * <p>
 * Best Practice: @Embeddable is preferred over @IdClass for composite keys
 * because it provides better encapsulation and type safety
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class EmployeeProjectId implements Serializable {

    /**
     * Employee ID (references Employee.empId)
     */
    @Column(name = "emp_id")
    private Long empId;

    /**
     * Project ID (references Project.projectId)
     */
    @Column(name = "project_id")
    private Long projectId;
}
