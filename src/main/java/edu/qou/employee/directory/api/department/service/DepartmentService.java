package edu.qou.employee.directory.api.department.service;

import edu.qou.employee.directory.api.common.exception.DuplicateResourceException;
import edu.qou.employee.directory.api.common.exception.ResourceNotFoundException;
import edu.qou.employee.directory.api.department.model.dto.DepartmentRequest;
import edu.qou.employee.directory.api.department.model.dto.DepartmentResponse;
import edu.qou.employee.directory.api.department.model.dto.DepartmentSummaryResponse;

import java.util.List;

/**
 * Service interface for Department business logic
 */
public interface DepartmentService {

    /**
     * Create a new department
     * @param request Department creation request
     * @return Created department
     * @throws DuplicateResourceException if department name already exists
     */
    DepartmentResponse createDepartment(DepartmentRequest request);

    /**
     * Update an existing department
     * @param deptId Department ID
     * @param request Department update request
     * @return Updated department
     * @throws ResourceNotFoundException if department not found
     * @throws DuplicateResourceException if new name conflicts
     */
    DepartmentResponse updateDepartment(Long deptId, DepartmentRequest request);

    /**
     * Delete a department
     * @param deptId Department ID
     * @throws ResourceNotFoundException if department not found
     */
    void deleteDepartment(Long deptId);

    /**
     * Get department by ID
     * @param deptId Department ID
     * @return Department details
     * @throws ResourceNotFoundException if department not found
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
     * @throws ResourceNotFoundException if department not found
     */
    DepartmentResponse getDepartmentByName(String deptName);

    /**
     * Assign a manager to a department
     * @param deptId Department ID
     * @param managerId User ID of the manager
     * @return Updated department
     * @throws ResourceNotFoundException if department or user not found
     */
    DepartmentResponse assignManager(Long deptId, Long managerId);

    /**
     * Remove manager from a department
     * @param deptId Department ID
     * @return Updated department
     * @throws ResourceNotFoundException if department not found
     */
    DepartmentResponse removeManager(Long deptId);
}
