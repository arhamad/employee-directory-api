package edu.qou.employee.directory.api.employee.model.mapper;

import edu.qou.employee.directory.api.employee.model.dto.ContractEmployeeRequest;
import edu.qou.employee.directory.api.employee.model.dto.ContractEmployeeResponse;
import edu.qou.employee.directory.api.employee.model.entity.ContractEmployee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

/**
 * MapStruct mapper for ContractEmployee entity ↔ DTOs
 */
@Mapper
public interface ContractEmployeeMapper {

    /**
     * Convert entity to response DTO
     * Maps department.deptId and employeeTypeEnum
     */
    @Mapping(source = "department.deptId", target = "deptId")
    @Mapping(source = "employeeTypeEnum", target = "employeeType")
    ContractEmployeeResponse toResponse(ContractEmployee employee);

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
    ContractEmployee toEntity(ContractEmployeeRequest request);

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
    void updateEntityFromRequest(ContractEmployeeRequest request, @MappingTarget ContractEmployee employee);
}
