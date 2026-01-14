package edu.qou.employee.directory.api.employee.model.mapper;

import edu.qou.employee.directory.api.employee.model.dto.FullTimeEmployeeRequest;
import edu.qou.employee.directory.api.employee.model.dto.FullTimeEmployeeResponse;
import edu.qou.employee.directory.api.employee.model.entity.FullTimeEmployee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper for FullTimeEmployee entity ↔ DTOs
 */
@Mapper
public interface FullTimeEmployeeMapper {

    /**
     * Convert entity to response DTO
     * Maps department.deptId and employeeTypeEnum
     */
    @Mapping(source = "department.deptId", target = "deptId")
    @Mapping(source = "employeeTypeEnum", target = "employeeType")
    FullTimeEmployeeResponse toResponse(FullTimeEmployee employee);

    /**
     * Convert request DTO to entity
     * Department reference is set in service layer
     * Ignores all generated/denormalized fields
     */
    @Mapping(target = "empId", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "employeeType", ignore = true)
    @Mapping(target = "departmentName", ignore = true)
    @Mapping(target = "projectCount", ignore = true)
    @Mapping(target = "employeeProjects", ignore = true)
    FullTimeEmployee toEntity(FullTimeEmployeeRequest request);

    /**
     * Update existing entity from request DTO
     * Department reference updated in service layer if needed
     */
    @Mapping(target = "empId", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "employeeType", ignore = true)
    @Mapping(target = "departmentName", ignore = true)
    @Mapping(target = "projectCount", ignore = true)
    @Mapping(target = "employeeProjects", ignore = true)
    void updateEntityFromRequest(FullTimeEmployeeRequest request, @MappingTarget FullTimeEmployee employee);
}
