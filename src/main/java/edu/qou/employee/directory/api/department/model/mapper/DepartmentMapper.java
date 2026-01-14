package edu.qou.employee.directory.api.department.model.mapper;

import edu.qou.employee.directory.api.auth.model.entity.User;
import edu.qou.employee.directory.api.department.model.dto.DepartmentRequest;
import edu.qou.employee.directory.api.department.model.dto.DepartmentResponse;
import edu.qou.employee.directory.api.department.model.dto.DepartmentSummaryResponse;
import edu.qou.employee.directory.api.department.model.dto.ManagerSummaryResponse;
import edu.qou.employee.directory.api.department.model.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

/**
 * MapStruct mapper for Department entity ↔ DTOs
 */
@Mapper
public interface DepartmentMapper {

    /**
     * Convert entity to full response DTO
     */
    DepartmentResponse toResponse(Department department);

    /**
     * Convert entity to summary response DTO
     */
    DepartmentSummaryResponse toSummaryResponse(Department department);

    /**
     * Convert list of entities to list of summary response DTOs
     */
    List<DepartmentSummaryResponse> toSummaryResponseList(List<Department> departments);

    /**
     * Convert request DTO to entity
     * Ignores generated/denormalized fields and manager (handled in service)
     */
    @Mapping(target = "deptId", ignore = true)
    @Mapping(target = "employeeCount", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "employees", ignore = true)
    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    Department toEntity(DepartmentRequest request);

    /**
     * Update existing entity from request DTO
     * Ignores generated/denormalized fields and manager (handled in service)
     */
    @Mapping(target = "deptId", ignore = true)
    @Mapping(target = "employeeCount", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "employees", ignore = true)
    @Mapping(target = "manager", ignore = true)
    @Mapping(target = "createdBy", ignore = true)
    @Mapping(target = "lastModifiedBy", ignore = true)
    @Mapping(target = "lastModifiedDate", ignore = true)
    void updateEntityFromRequest(DepartmentRequest request, @MappingTarget Department department);

    /**
     * Convert User entity to ManagerSummaryResponse
     */
    @Mapping(source = "id", target = "userId")
    ManagerSummaryResponse toManagerSummary(User user);
}
