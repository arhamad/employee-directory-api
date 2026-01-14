package edu.qou.employee.directory.api.department.controller;

import edu.qou.employee.directory.api.department.model.dto.DepartmentRequest;
import edu.qou.employee.directory.api.department.model.dto.DepartmentResponse;
import edu.qou.employee.directory.api.department.model.dto.DepartmentSummaryResponse;
import edu.qou.employee.directory.api.department.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Department endpoints
 * Base path: /api/v1/departments
 */
@RestController
@RequestMapping("/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    /**
     * Create a new department
     * POST /api/v1/departments
     * @param request Department creation request
     * @return Created department (201 CREATED)
     */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DepartmentResponse> createDepartment(@Valid @RequestBody DepartmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.createDepartment(request));
    }

    /**
     * Update an existing department
     * PUT /api/v1/departments/{deptId}
     * @param deptId Department ID
     * @param request Department update request
     * @return Updated department (200 OK)
     */
    @PutMapping("/{deptId}")
    @PreAuthorize("hasAnyRole('HR', 'ADMIN') or @userSecurityService.canManageDepartment(#deptId)")
    public ResponseEntity<DepartmentResponse> updateDepartment(
        @PathVariable Long deptId,
        @Valid @RequestBody DepartmentRequest request
    ) {
        return ResponseEntity.ok(departmentService.updateDepartment(deptId, request));
    }

    /**
     * Delete a department
     * DELETE /api/v1/departments/{deptId}
     * @param deptId Department ID
     * @return No content (204 NO CONTENT)
     */
    @DeleteMapping("/{deptId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long deptId) {
        departmentService.deleteDepartment(deptId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get department by ID
     * GET /api/v1/departments/{deptId}
     * @param deptId Department ID
     * @return Department details (200 OK)
     */
    @GetMapping("/{deptId}")
    @PreAuthorize("hasAnyRole('MANAGER', 'HR', 'ADMIN') or @userSecurityService.canAccessDepartment(#deptId)")
    public ResponseEntity<DepartmentResponse> getDepartmentById(@PathVariable Long deptId) {
        return ResponseEntity.ok(departmentService.getDepartmentById(deptId));
    }

    /**
     * Get all departments
     * GET /api/v1/departments
     * @return List of department summaries (200 OK)
     */
    @GetMapping
    public ResponseEntity<List<DepartmentSummaryResponse>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    /**
     * Search department by name
     * GET /api/v1/departments/search?name=xyz
     * @param name Department name
     * @return Department details (200 OK)
     */
    @GetMapping("/search")
    public ResponseEntity<DepartmentResponse> getDepartmentByName(@RequestParam String name) {
        return ResponseEntity.ok(departmentService.getDepartmentByName(name));
    }

    /**
     * Assign a manager to a department
     * PUT /api/v1/departments/{deptId}/manager/{managerId}
     * @param deptId Department ID
     * @param managerId User ID of the manager
     * @return Updated department (200 OK)
     */
    @PutMapping("/{deptId}/manager/{managerId}")
    @PreAuthorize("hasAnyRole('HR', 'ADMIN')")
    public ResponseEntity<DepartmentResponse> assignManager(
        @PathVariable Long deptId,
        @PathVariable Long managerId
    ) {
        return ResponseEntity.ok(departmentService.assignManager(deptId, managerId));
    }

    /**
     * Remove manager from a department
     * DELETE /api/v1/departments/{deptId}/manager
     * @param deptId Department ID
     * @return Updated department (200 OK)
     */
    @DeleteMapping("/{deptId}/manager")
    @PreAuthorize("hasAnyRole('HR', 'ADMIN')")
    public ResponseEntity<DepartmentResponse> removeManager(@PathVariable Long deptId) {
        return ResponseEntity.ok(departmentService.removeManager(deptId));
    }
}
