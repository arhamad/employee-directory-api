package edu.qou.employee.directory.api.project.controller;

import edu.qou.employee.directory.api.project.model.dto.EmployeeProjectAssignmentRequest;
import edu.qou.employee.directory.api.project.model.dto.EmployeeProjectResponse;
import edu.qou.employee.directory.api.project.service.EmployeeProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for EmployeeProject (assignment) endpoints
 * Base path: /api/v1/employee-projects
 */
@RestController
@RequestMapping("/v1/employee-projects")
@RequiredArgsConstructor
public class EmployeeProjectController {

    private final EmployeeProjectService employeeProjectService;

    /**
     * Assign an employee to a project
     * POST /api/v1/employee-projects
     * @param request Assignment request
     * @return Created assignment (201 CREATED)
     */
    @PostMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'HR', 'ADMIN')")
    public ResponseEntity<EmployeeProjectResponse> assignEmployeeToProject(
        @Valid @RequestBody EmployeeProjectAssignmentRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeProjectService.assignEmployeeToProject(request));
    }

    /**
     * Update an employee-project assignment
     * PUT /api/v1/employee-projects
     * @param request Assignment update request
     * @return Updated assignment (200 OK)
     */
    @PutMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'HR', 'ADMIN')")
    public ResponseEntity<EmployeeProjectResponse> updateAssignment(
        @Valid @RequestBody EmployeeProjectAssignmentRequest request
    ) {
        return ResponseEntity.ok(employeeProjectService.updateAssignment(request));
    }

    /**
     * Remove an employee from a project
     * DELETE /api/v1/employee-projects?empId=1&projectId=1
     * @param empId Employee ID
     * @param projectId Project ID
     * @return No content (204 NO CONTENT)
     */
    @DeleteMapping
    @PreAuthorize("hasAnyRole('MANAGER', 'HR', 'ADMIN')")
    public ResponseEntity<Void> removeEmployeeFromProject(
        @RequestParam Long empId,
        @RequestParam Long projectId
    ) {
        employeeProjectService.removeEmployeeFromProject(empId, projectId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get all projects for an employee
     * GET /api/v1/employee-projects/employee/{empId}
     * @param empId Employee ID
     * @return List of employee's project assignments (200 OK)
     */
    @GetMapping("/employee/{empId}")
    public ResponseEntity<List<EmployeeProjectResponse>> getProjectsByEmployee(@PathVariable Long empId) {
        return ResponseEntity.ok(employeeProjectService.getProjectsByEmployee(empId));
    }

    /**
     * Get all employees on a project
     * GET /api/v1/employee-projects/project/{projectId}
     * @param projectId Project ID
     * @return List of employees assigned to the project (200 OK)
     */
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<EmployeeProjectResponse>> getEmployeesByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(employeeProjectService.getEmployeesByProject(projectId));
    }
}
