package edu.qou.employee.directory.api.employee.repository;

import edu.qou.employee.directory.api.employee.model.entity.FullTimeEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Repository interface for FullTimeEmployee entity
 * Provides CRUD operations and custom queries specific to full-time employees
 */
@Repository
public interface FullTimeEmployeeRepository extends JpaRepository<FullTimeEmployee, Long> {

    /**
     * Find full-time employees with salary >= minimum
     * @param minSalary Minimum annual salary
     * @return List of full-time employees meeting criteria
     */
    @Query("SELECT f FROM FullTimeEmployee f WHERE f.annualSalary >= :minSalary")
    List<FullTimeEmployee> findByMinimumSalary(@Param("minSalary") BigDecimal minSalary);

    /**
     * Find full-time employees with vacation days >= minimum
     * @param minDays Minimum vacation days
     * @return List of full-time employees meeting criteria
     */
    @Query("SELECT f FROM FullTimeEmployee f WHERE f.vacationDays >= :minDays")
    List<FullTimeEmployee> findByMinimumVacationDays(@Param("minDays") Integer minDays);
}
