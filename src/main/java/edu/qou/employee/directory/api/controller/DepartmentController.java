package edu.qou.employee.directory.api.controller;

import edu.qou.employee.directory.api.model.dto.request.DepartmentRequest;
import edu.qou.employee.directory.api.model.dto.response.DepartmentResponse;
import edu.qou.employee.directory.api.model.dto.response.DepartmentSummaryResponse;
import edu.qou.employee.directory.api.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
}
