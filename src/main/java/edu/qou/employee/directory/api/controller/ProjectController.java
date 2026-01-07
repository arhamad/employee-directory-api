package edu.qou.employee.directory.api.controller;

import edu.qou.employee.directory.api.model.dto.request.ProjectRequest;
import edu.qou.employee.directory.api.model.dto.response.ProjectResponse;
import edu.qou.employee.directory.api.model.dto.response.ProjectSummaryResponse;
import edu.qou.employee.directory.api.model.enums.ProjectStatus;
import edu.qou.employee.directory.api.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for Project endpoints
 * Base path: /api/v1/projects
 */
@RestController
@RequestMapping("/v1/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    /**
     * Create a new project
     * POST /api/v1/projects
     * @param request Project creation request
     * @return Created project (201 CREATED)
     */
    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request));
    }

    /**
     * Update an existing project
     * PUT /api/v1/projects/{projectId}
     * @param projectId Project ID
     * @param request Project update request
     * @return Updated project (200 OK)
     */
    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> updateProject(
        @PathVariable Long projectId,
        @Valid @RequestBody ProjectRequest request
    ) {
        return ResponseEntity.ok(projectService.updateProject(projectId, request));
    }

    /**
     * Delete a project
     * DELETE /api/v1/projects/{projectId}
     * @param projectId Project ID
     * @return No content (204 NO CONTENT)
     */
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }

    /**
     * Get project by ID
     * GET /api/v1/projects/{projectId}
     * @param projectId Project ID
     * @return Project details (200 OK)
     */
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getProjectById(projectId));
    }

    /**
     * Get all projects with optional status filter
     * GET /api/v1/projects
     * GET /api/v1/projects?status=ACTIVE
     * @param status Optional project status filter
     * @return List of project summaries (200 OK)
     */
    @GetMapping
    public ResponseEntity<List<ProjectSummaryResponse>> getAllProjects(
        @RequestParam(required = false) ProjectStatus status
    ) {
        List<ProjectSummaryResponse> projects;
        if (status != null) {
            projects = projectService.getProjectsByStatus(status);
        } else {
            projects = projectService.getAllProjects();
        }
        return ResponseEntity.ok(projects);
    }
}
