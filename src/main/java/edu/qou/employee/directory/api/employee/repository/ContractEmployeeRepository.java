package edu.qou.employee.directory.api.employee.repository;

import edu.qou.employee.directory.api.employee.model.entity.ContractEmployee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

/**
 * Repository interface for ContractEmployee entity
 * Provides CRUD operations and custom queries specific to contract employees
 */
@Repository
public interface ContractEmployeeRepository extends JpaRepository<ContractEmployee, Long> {

    /**
     * Find contract employees whose contracts end within a date range
     * Useful for identifying contracts expiring soon
     * @param startDate Start of date range
     * @param endDate End of date range
     * @return List of contract employees with expiring contracts
     */
    @Query("SELECT c FROM ContractEmployee c WHERE c.contractEnd BETWEEN :startDate AND :endDate")
    List<ContractEmployee> findContractsEndingBetween(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );

    /**
     * Find contract employees by agency
     * @param agencyName Agency name
     * @return List of contract employees from the agency
     */
    @Query("SELECT c FROM ContractEmployee c WHERE c.agencyName = :agencyName")
    List<ContractEmployee> findByAgency(@Param("agencyName") String agencyName);
}
