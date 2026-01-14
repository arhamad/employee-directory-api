package edu.qou.employee.directory.api.project.repository;

import edu.qou.employee.directory.api.project.model.composite.EmployeeProjectId;
import edu.qou.employee.directory.api.project.model.entity.EmployeeProject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for EmployeeProject entity (M:N junction table)
 * Uses composite primary key (EmployeeProjectId)
 */
@Repository
public interface EmployeeProjectRepository extends JpaRepository<EmployeeProject, EmployeeProjectId> {

    /**
     * Find all projects assigned to an employee
     * @param empId Employee ID
     * @return List of employee-project assignments
     */
    List<EmployeeProject> findByEmployee_EmpId(Long empId);

    /**
     * Find all employees assigned to a project
     * @param projectId Project ID
     * @return List of employee-project assignments
     */
    List<EmployeeProject> findByProject_ProjectId(Long projectId);

    /**
     * Find projects where employee is the lead
     * @param empId Employee ID
     * @return List of projects where employee is lead
     */
    @Query("SELECT ep FROM EmployeeProject ep WHERE ep.employee.empId = :empId AND ep.isLead = true")
    List<EmployeeProject> findLeadProjectsByEmployee(@Param("empId") Long empId);

    /**
     * Find the project lead for a specific project
     * @param projectId Project ID
     * @return Optional containing the lead employee-project assignment
     */
    @Query("SELECT ep FROM EmployeeProject ep WHERE ep.project.projectId = :projectId AND ep.isLead = true")
    Optional<EmployeeProject> findProjectLead(@Param("projectId") Long projectId);

    /**
     * Check if an employee is assigned to a project
     * @param empId Employee ID
     * @param projectId Project ID
     * @return true if assignment exists
     */
    boolean existsByEmployee_EmpIdAndProject_ProjectId(Long empId, Long projectId);
}
