package edu.qou.employee.directory.api.project.model.mapper;

import edu.qou.employee.directory.api.project.model.dto.EmployeeProjectAssignmentRequest;
import edu.qou.employee.directory.api.project.model.dto.EmployeeProjectResponse;
import edu.qou.employee.directory.api.employee.model.entity.Employee;
import edu.qou.employee.directory.api.project.model.entity.EmployeeProject;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * MapStruct mapper for EmployeeProject entity ↔ DTOs
 * Both entity and DTO use Boolean for isLead (Hibernate's YesNoConverter handles DB conversion)
 */
@Mapper
public interface EmployeeProjectMapper {

    /**
     * Convert entity to response DTO (record)
     * Computes employee name from entity
     */
    @Mapping(source = "employee.empId", target = "empId")
    @Mapping(source = "employee", target = "employeeName", qualifiedByName = "formatEmployeeName")
    @Mapping(source = "project.projectId", target = "projectId")
    @Mapping(source = "project.projectName", target = "projectName")
    EmployeeProjectResponse toResponse(EmployeeProject employeeProject);

    /**
     * Convert request DTO (record) to entity
     * Employee and Project references set in service layer
     * Composite key (@EmbeddedId) set in service layer
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "employee", ignore = true)
    @Mapping(target = "project", ignore = true)
    EmployeeProject toEntity(EmployeeProjectAssignmentRequest request);

    /**
     * Format employee name from entity
     */
    @Named("formatEmployeeName")
    default String formatEmployeeName(Employee employee) {
        if (employee == null) {
            return null;
        }
        return employee.getFirstName() + " " + employee.getLastName();
    }
}
