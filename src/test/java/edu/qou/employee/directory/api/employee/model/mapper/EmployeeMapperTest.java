package edu.qou.employee.directory.api.employee.model.mapper;

import edu.qou.employee.directory.api.department.model.entity.Department;
import edu.qou.employee.directory.api.employee.model.dto.EmployeeSummaryResponse;
import edu.qou.employee.directory.api.employee.model.entity.FullTimeEmployee;
import edu.qou.employee.directory.api.employee.model.enums.EmployeeType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit Test for EmployeeMapper
 * Tests MapStruct mapping with @Named custom methods
 */
@SpringBootTest(classes = {EmployeeMapperImpl.class})
@ActiveProfiles("test")
class EmployeeMapperTest {

    @Autowired
    private EmployeeMapper employeeMapper;

    @Test
    void shouldFormatFullNameCorrectly() {
        // Given
        FullTimeEmployee employee = new FullTimeEmployee();
        employee.setFirstName("John");
        employee.setLastName("Doe");

        // When
        String fullName = employeeMapper.formatFullName(employee);

        // Then
        assertThat(fullName).isEqualTo("John Doe");
    }

    @Test
    void shouldMapEmployeeToSummaryResponse() {
        // Given
        Department department = Department.builder()
                .deptId(1L)
                .deptName("Engineering")
                .build();

        FullTimeEmployee employee = new FullTimeEmployee();
        employee.setEmpId(100L);
        employee.setFirstName("Jane");
        employee.setLastName("Smith");
        employee.setEmail("jane.smith@example.com");
        employee.setPhone("555-1234");
        employee.setHireDate(LocalDate.of(2020, 1, 15));
        employee.setDepartment(department);
        employee.setDepartmentName("Engineering");  // Denormalized field
        employee.setProjectCount(3);  // Denormalized field
        employee.setAnnualSalary(new BigDecimal("75000.00"));
        employee.setVacationDays(20);
        employee.setBenefits("Health, Dental, 401k");

        // When
        EmployeeSummaryResponse response = employeeMapper.toSummaryResponse(employee);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.empId()).isEqualTo(100L);
        assertThat(response.fullName()).isEqualTo("Jane Smith");
        assertThat(response.email()).isEqualTo("jane.smith@example.com");
        assertThat(response.departmentName()).isEqualTo("Engineering");
        assertThat(response.employeeType()).isEqualTo(EmployeeType.FULL_TIME);
        assertThat(response.projectCount()).isEqualTo(3);
    }

    @Test
    void shouldHandleNullEmployee() {
        // Given
        FullTimeEmployee employee = null;

        // When
        EmployeeSummaryResponse response = employeeMapper.toSummaryResponse(employee);
        String fullName = employeeMapper.formatFullName(employee);

        // Then
        assertThat(response).isNull();
        assertThat(fullName).isNull();
    }
}
