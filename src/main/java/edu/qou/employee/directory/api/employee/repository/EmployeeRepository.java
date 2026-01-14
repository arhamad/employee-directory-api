package edu.qou.employee.directory.api.employee.repository;

import edu.qou.employee.directory.api.employee.model.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Employee entity (abstract superclass)
 * Provides CRUD operations and custom queries for all employee types
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Find employee by email
     * @param email Employee email
     * @return Optional containing employee if found
     */
    Optional<Employee> findByEmail(String email);

    /**
     * Check if employee exists by email
     * @param email Employee email
     * @return true if employee exists
     */
    boolean existsByEmail(String email);

    /**
     * Find all employees in a department
     * @param deptId Department ID
     * @return List of employees in the department
     */
    List<Employee> findByDepartment_DeptId(Long deptId);

    /**
     * Find all employees in a department (alternative query method)
     * @param deptId Department ID
     * @return List of employees in the department
     */
    @Query("SELECT e FROM Employee e WHERE e.department.deptId = :deptId")
    List<Employee> findByDepartmentId(@Param("deptId") Long deptId);

    /**
     * Find employees by type (FullTimeEmployee or ContractEmployee)
     * Uses TYPE operator to filter by inheritance hierarchy
     * @param employeeType Employee class type
     * @return List of employees of the specified type
     */
    @Query("SELECT e FROM Employee e WHERE TYPE(e) = :employeeType")
    List<Employee> findByEmployeeType(@Param("employeeType") Class<? extends Employee> employeeType);
}
