package edu.qou.employee.directory.api.employee.model.mapper;

import edu.qou.employee.directory.api.employee.model.dto.EmployeeSummaryResponse;
import edu.qou.employee.directory.api.employee.model.entity.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

/**
 * MapStruct mapper for Employee entity (base class) ↔ DTOs
 * Handles conversion to summary response
 */
@Mapper
public interface EmployeeMapper {

    /**
     * Convert Employee entity to EmployeeSummaryResponse (record)
     * Computes full name from firstName + lastName
     */
    @Mapping(target = "fullName", source = ".", qualifiedByName = "formatFullName")
    @Mapping(target = "employeeType", expression = "java(employee.getEmployeeTypeEnum())")
    EmployeeSummaryResponse toSummaryResponse(Employee employee);

    /**
     * Format full name from employee entity
     */
    @Named("formatFullName")
    default String formatFullName(Employee employee) {
        if (employee == null) {
            return null;
        }
        return employee.getFirstName() + " " + employee.getLastName();
    }
}
