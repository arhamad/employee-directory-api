package edu.qou.employee.directory.api.employee.model.dto;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * Abstract base response DTO for Employee
 * Supports polymorphic JSON serialization with @JsonTypeInfo
 * <p>
 * Subclasses: FullTimeEmployeeResponse, ContractEmployeeResponse
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "employeeType"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = FullTimeEmployeeResponse.class, name = "FULL_TIME"),
    @JsonSubTypes.Type(value = ContractEmployeeResponse.class, name = "CONTRACT")
})
public abstract class EmployeeResponse {

    private Long empId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDate hireDate;
    private Long deptId;
    private String departmentName;
    private Integer projectCount;
    private EmployeeType employeeType;
}
