package edu.qou.employee.directory.api.project.service.impl;

import edu.qou.employee.directory.api.project.model.dto.ProjectRequest;
import edu.qou.employee.directory.api.project.model.dto.ProjectResponse;
import edu.qou.employee.directory.api.project.model.dto.ProjectSummaryResponse;
import edu.qou.employee.directory.api.common.exception.ResourceNotFoundException;
import edu.qou.employee.directory.api.project.model.mapper.ProjectMapper;
import edu.qou.employee.directory.api.project.model.entity.Project;
import edu.qou.employee.directory.api.project.model.enums.ProjectStatus;
import edu.qou.employee.directory.api.project.repository.ProjectRepository;
import edu.qou.employee.directory.api.project.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of ProjectService
 * Handles project business logic with transaction management
 */
@Service
@Transactional
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMapper projectMapper;

    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        Project project = projectMapper.toEntity(request);
        Project saved = projectRepository.save(project);
        return projectMapper.toResponse(saved);
    }

    @Override
    public ProjectResponse updateProject(Long projectId, ProjectRequest request) {
        Project project = projectRepository.findById(projectId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with ID: " + projectId
            ));

        projectMapper.updateEntityFromRequest(request, project);
        Project updated = projectRepository.save(project);
        return projectMapper.toResponse(updated);
    }

    @Override
    public void deleteProject(Long projectId) {
        if (!projectRepository.existsById(projectId)) {
            throw new ResourceNotFoundException(
                "Project not found with ID: " + projectId
            );
        }
        projectRepository.deleteById(projectId);
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(Long projectId) {
        Project project = projectRepository.findById(projectId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with ID: " + projectId
            ));
        return projectMapper.toResponse(project);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectSummaryResponse> getAllProjects() {
        List<Project> projects = projectRepository.findAll();
        return projectMapper.toSummaryResponseList(projects);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectSummaryResponse> getProjectsByStatus(ProjectStatus status) {
        List<Project> projects = projectRepository.findByStatus(status);
        return projectMapper.toSummaryResponseList(projects);
    }
}
