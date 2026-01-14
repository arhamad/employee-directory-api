package edu.qou.employee.directory.api.employee.service;

import edu.qou.employee.directory.api.common.exception.BusinessValidationException;
import edu.qou.employee.directory.api.common.exception.DuplicateResourceException;
import edu.qou.employee.directory.api.common.exception.ResourceNotFoundException;
import edu.qou.employee.directory.api.employee.model.dto.ContractEmployeeRequest;
import edu.qou.employee.directory.api.employee.model.dto.FullTimeEmployeeRequest;
import edu.qou.employee.directory.api.employee.model.dto.ContractEmployeeResponse;
import edu.qou.employee.directory.api.employee.model.dto.EmployeeResponse;
import edu.qou.employee.directory.api.employee.model.dto.EmployeeSummaryResponse;
import edu.qou.employee.directory.api.employee.model.dto.FullTimeEmployeeResponse;
import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;

import java.util.List;

/**
 * Service interface for Employee business logic
 * Handles both full-time and contract employees
 */
public interface EmployeeService {

    /**
     * Create a new full-time employee
     * @param request Full-time employee creation request
     * @return Created full-time employee
     * @throws DuplicateResourceException if email already exists
     * @throws ResourceNotFoundException if department not found
     */
    FullTimeEmployeeResponse createFullTimeEmployee(FullTimeEmployeeRequest request);

    /**
     * Create a new contract employee
     * @param request Contract employee creation request
     * @return Created contract employee
     * @throws DuplicateResourceException if email already exists
     * @throws ResourceNotFoundException if department not found
     * @throws BusinessValidationException if contract dates invalid
     */
    ContractEmployeeResponse createContractEmployee(ContractEmployeeRequest request);

    /**
     * Update an existing full-time employee
     * @param empId Employee ID
     * @param request Full-time employee update request
     * @return Updated full-time employee
     * @throws ResourceNotFoundException if employee not found
     * @throws DuplicateResourceException if new email conflicts
     */
    FullTimeEmployeeResponse updateFullTimeEmployee(Long empId, FullTimeEmployeeRequest request);

    /**
     * Update an existing contract employee
     * @param empId Employee ID
     * @param request Contract employee update request
     * @return Updated contract employee
     * @throws ResourceNotFoundException if employee not found
     * @throws DuplicateResourceException if new email conflicts
     * @throws BusinessValidationException if contract dates invalid
     */
    ContractEmployeeResponse updateContractEmployee(Long empId, ContractEmployeeRequest request);

    /**
     * Delete an employee (any type)
     * @param empId Employee ID
     * @throws ResourceNotFoundException if employee not found
     */
    void deleteEmployee(Long empId);

    /**
     * Get employee by ID (polymorphic response)
     * @param empId Employee ID
     * @return Employee details (FullTime or Contract)
     * @throws ResourceNotFoundException if employee not found
     */
    EmployeeResponse getEmployeeById(Long empId);

    /**
     * Get all employees (summary view)
     * @return List of employee summaries
     */
    List<EmployeeSummaryResponse> getAllEmployees();

    /**
     * Get employees by department
     * @param deptId Department ID
     * @return List of employee summaries in the department
     */
    List<EmployeeSummaryResponse> getEmployeesByDepartment(Long deptId);

    /**
     * Get employees by type
     * @param employeeType Employee type (FULL_TIME or CONTRACT)
     * @return List of employee summaries of the specified type
     */
    List<EmployeeSummaryResponse> getEmployeesByType(EmployeeType employeeType);
}
