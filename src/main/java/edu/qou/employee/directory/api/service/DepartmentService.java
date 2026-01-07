package edu.qou.employee.directory.api.service;

import edu.qou.employee.directory.api.model.dto.request.DepartmentRequest;
import edu.qou.employee.directory.api.model.dto.response.DepartmentResponse;
import edu.qou.employee.directory.api.model.dto.response.DepartmentSummaryResponse;

import java.util.List;

/**
 * Service interface for Department business logic
 */
public interface DepartmentService {

    /**
     * Create a new department
     * @param request Department creation request
     * @return Created department
     * @throws edu.qou.employee.directory.api.exception.DuplicateResourceException if department name already exists
     */
    DepartmentResponse createDepartment(DepartmentRequest request);

    /**
     * Update an existing department
     * @param deptId Department ID
     * @param request Department update request
     * @return Updated department
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if department not found
     * @throws edu.qou.employee.directory.api.exception.DuplicateResourceException if new name conflicts
     */
    DepartmentResponse updateDepartment(Long deptId, DepartmentRequest request);

    /**
     * Delete a department
     * @param deptId Department ID
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if department not found
     */
    void deleteDepartment(Long deptId);

    /**
     * Get department by ID
     * @param deptId Department ID
     * @return Department details
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if department not found
     */
    DepartmentResponse getDepartmentById(Long deptId);

    /**
     * Get all departments (summary view)
     * @return List of department summaries
     */
    List<DepartmentSummaryResponse> getAllDepartments();

    /**
     * Get department by name
     * @param deptName Department name
     * @return Department details
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if department not found
     */
    DepartmentResponse getDepartmentByName(String deptName);
}
