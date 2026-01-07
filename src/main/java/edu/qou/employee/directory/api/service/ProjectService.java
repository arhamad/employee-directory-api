package edu.qou.employee.directory.api.service;

import edu.qou.employee.directory.api.model.dto.request.ProjectRequest;
import edu.qou.employee.directory.api.model.dto.response.ProjectResponse;
import edu.qou.employee.directory.api.model.dto.response.ProjectSummaryResponse;
import edu.qou.employee.directory.api.model.enums.ProjectStatus;

import java.util.List;

/**
 * Service interface for Project business logic
 */
public interface ProjectService {

    /**
     * Create a new project
     * @param request Project creation request
     * @return Created project
     */
    ProjectResponse createProject(ProjectRequest request);

    /**
     * Update an existing project
     * @param projectId Project ID
     * @param request Project update request
     * @return Updated project
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if project not found
     */
    ProjectResponse updateProject(Long projectId, ProjectRequest request);

    /**
     * Delete a project
     * @param projectId Project ID
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if project not found
     */
    void deleteProject(Long projectId);

    /**
     * Get project by ID
     * @param projectId Project ID
     * @return Project details
     * @throws edu.qou.employee.directory.api.exception.ResourceNotFoundException if project not found
     */
    ProjectResponse getProjectById(Long projectId);

    /**
     * Get all projects (summary view)
     * @return List of project summaries
     */
    List<ProjectSummaryResponse> getAllProjects();

    /**
     * Get projects by status
     * @param status Project status
     * @return List of project summaries with the specified status
     */
    List<ProjectSummaryResponse> getProjectsByStatus(ProjectStatus status);
}
