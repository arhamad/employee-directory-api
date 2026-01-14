package edu.qou.employee.directory.api.project.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import edu.qou.employee.directory.api.common.model.BaseEntity;
import edu.qou.employee.directory.api.project.model.enums.ProjectStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Project entity
 * Represents projects with M:N relationship to employees via EmployeeProject
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity(name = "Project")
@Table(name = "projects")
public class Project extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "proj_seq")
    @SequenceGenerator(name = "proj_seq", sequenceName = "seq_proj", allocationSize = 1)
    @Column(name = "project_id")
    private Long projectId;

    @Column(name = "project_name", nullable = false, length = 100)
    @NotBlank(message = "Project name is required")
    @Size(max = 100, message = "Project name cannot exceed 100 characters")
    private String projectName;

    @Column(name = "description", length = 500)
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "budget", precision = 12, scale = 2)
    @PositiveOrZero(message = "Budget cannot be negative")
    private BigDecimal budget;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private ProjectStatus status;

    /**
     * DENORMALIZED field: Count of employees assigned to this project
     * Maintained by database trigger, read-only in JPA
     */
    @Column(name = "employee_count", insertable = false, updatable = false)
    private Integer employeeCount;

    /**
     * Bidirectional relationship with EmployeeProject
     */
    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    @Builder.Default
    private Set<EmployeeProject> employeeProjects = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Project project = (Project) o;
        return Objects.equals(projectId, project.projectId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(projectId);
    }
}
