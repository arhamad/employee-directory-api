package edu.qou.employee.directory.api.service;

import edu.qou.employee.directory.api.model.dto.request.EmployeeProjectAssignmentRequest;
import edu.qou.employee.directory.api.model.dto.response.EmployeeProjectResponse;

import java.util.List;

/**
 * Service interface for EmployeeProject (assignment) business logic
 */
public interface EmployeeProjectService {

    /**
     * Assign an employee to a project
     * @param request Assignment request
     * @return Created assignment
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if employee or project not found
     * @throws edu.qou.employee.directory.api.exception.DuplicateResourceException if assignment already exists
     */
    EmployeeProjectResponse assignEmployeeToProject(EmployeeProjectAssignmentRequest request);

    /**
     * Update an employee-project assignment
     * @param request Assignment update request
     * @return Updated assignment
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if assignment not found
     */
    EmployeeProjectResponse updateAssignment(EmployeeProjectAssignmentRequest request);

    /**
     * Remove an employee from a project
     * @param empId Employee ID
     * @param projectId Project ID
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if assignment not found
     */
    void removeEmployeeFromProject(Long empId, Long projectId);

    /**
     * Get all projects for an employee
     * @param empId Employee ID
     * @return List of employee's project assignments
     */
    List<EmployeeProjectResponse> getProjectsByEmployee(Long empId);

    /**
     * Get all employees on a project
     * @param projectId Project ID
     * @return List of employees assigned to the project
     */
    List<EmployeeProjectResponse> getEmployeesByProject(Long projectId);
}
