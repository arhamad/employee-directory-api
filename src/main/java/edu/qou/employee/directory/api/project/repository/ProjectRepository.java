package edu.qou.employee.directory.api.project.repository;

import edu.qou.employee.directory.api.project.model.entity.Project;
import edu.qou.employee.directory.api.project.model.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Project entity
 * Provides CRUD operations and custom queries
 */
@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    /**
     * Find projects by status
     * @param status Project status (ACTIVE, COMPLETED, ON_HOLD)
     * @return List of projects with the specified status
     */
    List<Project> findByStatus(ProjectStatus status);

    /**
     * Find projects starting on or after a specific date
     * @param startDate Minimum start date
     * @return List of projects starting on or after the date
     */
    @Query("SELECT p FROM Project p WHERE p.startDate >= :startDate")
    List<Project> findProjectsStartingAfter(@Param("startDate") LocalDate startDate);

    /**
     * Find project by ID with eagerly loaded employees
     * Uses JOIN FETCH to avoid N+1 queries
     * @param projectId Project ID
     * @return Optional containing project with employee assignments
     */
    @Query("SELECT p FROM Project p LEFT JOIN FETCH p.employeeProjects ep WHERE p.projectId = :projectId")
    Optional<Project> findByIdWithEmployees(@Param("projectId") Long projectId);
}
