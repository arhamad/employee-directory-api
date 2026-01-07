package edu.qou.employee.directory.api.controller;

import edu.qou.employee.directory.api.model.dto.request.ContractEmployeeRequest;
import edu.qou.employee.directory.api.model.dto.request.FullTimeEmployeeRequest;
import edu.qou.employee.directory.api.model.dto.response.ContractEmployeeResponse;
import edu.qou.employee.directory.api.model.dto.response.EmployeeResponse;
import edu.qou.employee.directory.api.model.dto.response.EmployeeSummaryResponse;
import edu.qou.employee.directory.api.model.dto.response.FullTimeEmployeeResponse;
import edu.qou.employee.directory.api.model.enums.EmployeeType;
import edu.qou.employee.directory.api.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Employee endpoints
 * Base path: /api/v1/employees
 * Handles both full-time and contract employees
 */
@RestController
@RequestMapping("/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    /**
     * Create a new full-time employee
     * POST /api/v1/employees/full-time
     * @param request Full-time employee creation request
     * @return Created full-time employee (201 CREATED)
     */
    @PostMapping("/full-time")
    public ResponseEntity<FullTimeEmployeeResponse> createFullTimeEmployee(
        @Valid @RequestBody FullTimeEmployeeRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createFullTimeEmployee(request));
    }

    /**
     * Create a new contract employee
     * POST /api/v1/employees/contract
     * @param request Contract employee creation request
     * @return Created contract employee (201 CREATED)
     */
    @PostMapping("/contract")
    public ResponseEntity<ContractEmployeeResponse> createContractEmployee(
        @Valid @RequestBody ContractEmployeeRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createContractEmployee(request));
    }

    /**
     * Update an existing full-time employee
     * PUT /api/v1/employees/full-time/{empId}
     * @param empId Employee ID
     * @param request Full-time employee update request
     * @return Updated full-time employee (200 OK)
     */
    @PutMapping("/full-time/{empId}")
    public ResponseEntity<FullTimeEmployeeResponse> updateFullTimeEmployee(
        @PathVariable Long empId,
        @Valid @RequestBody FullTimeEmployeeRequest request
    ) {
        return ResponseEntity.ok(employeeService.updateFullTimeEmployee(empId, request));
    }

    /**
     * Update an existing contract employee
     * PUT /api/v1/employees/contract/{empId}
     * @param empId Employee ID
     * @param request Contract employee update request
     * @return Updated contract employee (200 OK)
     */
    @PutMapping("/contract/{empId}")
    public ResponseEntity<ContractEmployeeResponse> updateContractEmployee(
        @PathVariable Long empId,
        @Valid @RequestBody ContractEmployeeRequest request
    ) {
        return ResponseEntity.ok(employeeService.updateContractEmployee(empId, request));
    }

    /**
     * Delete an employee
     * DELETE /api/v1/employees/{empId}
     * @param empId Employee ID
     * @return No content (204 NO CONTENT)
     */
    @DeleteMapping("/{empId}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long empId) {
        employeeService.deleteEmployee(empId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get employee by ID (polymorphic response)
     * GET /api/v1/employees/{empId}
     * @param empId Employee ID
     * @return Employee details (200 OK)
     */
    @GetMapping("/{empId}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable Long empId) {
        return ResponseEntity.ok(employeeService.getEmployeeById(empId));
    }

    /**
     * Get all employees with optional filters
     * GET /api/v1/employees
     * GET /api/v1/employees?deptId=1
     * GET /api/v1/employees?type=FULL_TIME
     * @param deptId Optional department ID filter
     * @param type Optional employee type filter
     * @return List of employee summaries (200 OK)
     */
    @GetMapping
    public ResponseEntity<List<EmployeeSummaryResponse>> getAllEmployees(
        @RequestParam(required = false) Long deptId,
        @RequestParam(required = false) EmployeeType type
    ) {
        List<EmployeeSummaryResponse> employees;
        if (deptId != null) {
            employees = employeeService.getEmployeesByDepartment(deptId);
        } else if (type != null) {
            employees = employeeService.getEmployeesByType(type);
        } else {
            employees = employeeService.getAllEmployees();
        }
        return ResponseEntity.ok(employees);
    }
}
