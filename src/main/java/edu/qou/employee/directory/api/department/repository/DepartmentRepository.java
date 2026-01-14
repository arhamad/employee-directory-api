package edu.qou.employee.directory.api.department.repository;

import edu.qou.employee.directory.api.department.model.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Department entity
 * Provides CRUD operations and custom queries
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    /**
     * Find department by name
     * @param deptName Department name
     * @return Optional containing department if found
     */
    Optional<Department> findByDeptName(String deptName);

    /**
     * Check if department exists by name
     * @param deptName Department name
     * @return true if department exists
     */
    boolean existsByDeptName(String deptName);

    /**
     * Find department by ID with eagerly loaded employees
     * Uses JOIN FETCH to avoid N+1 queries
     * @param deptId Department ID
     * @return Optional containing department with employees
     */
    @Query("SELECT d FROM Department d LEFT JOIN FETCH d.employees WHERE d.deptId = :deptId")
    Optional<Department> findByIdWithEmployees(@Param("deptId") Long deptId);
}
