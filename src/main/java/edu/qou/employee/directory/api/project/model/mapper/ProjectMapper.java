package edu.qou.employee.directory.api.project.model.mapper;

import edu.qou.employee.directory.api.project.model.dto.ProjectRequest;
import edu.qou.employee.directory.api.project.model.dto.ProjectResponse;
import edu.qou.employee.directory.api.project.model.dto.ProjectSummaryResponse;
import edu.qou.employee.directory.api.project.model.entity.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * MapStruct mapper for Project entity ↔ DTOs
 */
@Mapper
public interface ProjectMapper {

    /**
     * Convert entity to full response DTO
     */
    ProjectResponse toResponse(Project project);

    /**
     * Convert entity to summary response DTO
     */
    ProjectSummaryResponse toSummaryResponse(Project project);

    /**
     * Convert list of entities to list of summary response DTOs
     */
    List<ProjectSummaryResponse> toSummaryResponseList(List<Project> projects);

    /**
     * Convert request DTO to entity
     * Ignores generated/denormalized fields
     */
    @Mapping(target = "projectId", ignore = true)
    @Mapping(target = "employeeCount", ignore = true)
    @Mapping(target = "employeeProjects", ignore = true)
    Project toEntity(ProjectRequest request);

    /**
     * Update existing entity from request DTO
     * Ignores generated/denormalized fields
     */
    @Mapping(target = "projectId", ignore = true)
    @Mapping(target = "employeeCount", ignore = true)
    @Mapping(target = "employeeProjects", ignore = true)
    void updateEntityFromRequest(ProjectRequest request, @MappingTarget Project project);
}
