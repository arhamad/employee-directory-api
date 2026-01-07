package edu.qou.employee.directory.api.service.impl;

import edu.qou.employee.directory.api.exception.BusinessValidationException;
import edu.qou.employee.directory.api.exception.DuplicateResourceException;
import edu.qou.employee.directory.api.exception.ResourceNotFoundException;
import edu.qou.employee.directory.api.model.dto.request.ContractEmployeeRequest;
import edu.qou.employee.directory.api.model.dto.request.FullTimeEmployeeRequest;
import edu.qou.employee.directory.api.model.dto.response.ContractEmployeeResponse;
import edu.qou.employee.directory.api.model.dto.response.EmployeeResponse;
import edu.qou.employee.directory.api.model.dto.response.EmployeeSummaryResponse;
import edu.qou.employee.directory.api.model.dto.response.FullTimeEmployeeResponse;
import edu.qou.employee.directory.api.model.entity.ContractEmployee;
import edu.qou.employee.directory.api.model.entity.Department;
import edu.qou.employee.directory.api.model.entity.Employee;
import edu.qou.employee.directory.api.model.entity.FullTimeEmployee;
import edu.qou.employee.directory.api.model.enums.EmployeeType;
import edu.qou.employee.directory.api.model.mapper.ContractEmployeeMapper;
import edu.qou.employee.directory.api.model.mapper.EmployeeMapper;
import edu.qou.employee.directory.api.model.mapper.FullTimeEmployeeMapper;
import edu.qou.employee.directory.api.repository.ContractEmployeeRepository;
import edu.qou.employee.directory.api.repository.DepartmentRepository;
import edu.qou.employee.directory.api.repository.EmployeeRepository;
import edu.qou.employee.directory.api.repository.FullTimeEmployeeRepository;
import edu.qou.employee.directory.api.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of EmployeeService
 * Handles both full-time and contract employee business logic
 */
@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final FullTimeEmployeeRepository fullTimeEmployeeRepository;
    private final ContractEmployeeRepository contractEmployeeRepository;
    private final DepartmentRepository departmentRepository;
    private final FullTimeEmployeeMapper fullTimeEmployeeMapper;
    private final ContractEmployeeMapper contractEmployeeMapper;
    private final EmployeeMapper employeeMapper;

    @Override
    public FullTimeEmployeeResponse createFullTimeEmployee(FullTimeEmployeeRequest request) {
        // Check for duplicate email
        if (employeeRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                "Employee with email '" + request.email() + "' already exists"
            );
        }

        // Fetch and validate department
        Department department = departmentRepository.findById(request.deptId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Department not found with ID:  " + request.deptId()
            ));

        FullTimeEmployee employee = fullTimeEmployeeMapper.toEntity(request);
        employee.setDepartment(department);

        FullTimeEmployee saved = fullTimeEmployeeRepository.save(employee);
        return fullTimeEmployeeMapper.toResponse(saved);
    }

    @Override
    public ContractEmployeeResponse createContractEmployee(ContractEmployeeRequest request) {
        // Validate contract dates
        if (request.contractEnd().isBefore(request.contractStart())) {
            throw new BusinessValidationException(
                "Contract end date must be after start date"
            );
        }

        // Check for duplicate email
        if (employeeRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                "Employee with email '" + request.email() + "' already exists"
            );
        }

        // Fetch and validate department
        Department department = departmentRepository.findById(request.deptId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Department not found with ID:   " + request.deptId()
            ));

        ContractEmployee employee = contractEmployeeMapper.toEntity(request);
        employee.setDepartment(department);

        ContractEmployee saved = contractEmployeeRepository.save(employee);
        return contractEmployeeMapper.toResponse(saved);
    }

    @Override
    public FullTimeEmployeeResponse updateFullTimeEmployee(Long empId, FullTimeEmployeeRequest request) {
        FullTimeEmployee employee = fullTimeEmployeeRepository.findById(empId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Full-time employee not found with ID: " + empId
            ));

        // Check email uniqueness if changed
        if (!employee.getEmail().equals(request.email())
            && employeeRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                "Employee with email '" + request.email() + "' already exists"
            );
        }

        // Update department if changed
        if (!employee.getDepartment().getDeptId().equals(request.deptId())) {
            Department department = departmentRepository.findById(request.deptId())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Department not found with ID: " + request.deptId()
                ));
            employee.setDepartment(department);
        }

        fullTimeEmployeeMapper.updateEntityFromRequest(request, employee);
        FullTimeEmployee updated = fullTimeEmployeeRepository.save(employee);
        return fullTimeEmployeeMapper.toResponse(updated);
    }

    @Override
    public ContractEmployeeResponse updateContractEmployee(Long empId, ContractEmployeeRequest request) {
        ContractEmployee employee = contractEmployeeRepository.findById(empId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Contract employee not found with ID: " + empId
            ));

        // Validate contract dates
        if (request.contractEnd().isBefore(request.contractStart())) {
            throw new BusinessValidationException(
                "Contract end date must be after start date"
            );
        }

        // Check email uniqueness if changed
        if (!employee.getEmail().equals(request.email())
            && employeeRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException(
                "Employee with email '" + request.email() + "' already exists"
            );
        }

        // Update department if changed
        if (!employee.getDepartment().getDeptId().equals(request.deptId())) {
            Department department = departmentRepository.findById(request.deptId())
                .orElseThrow(() -> new ResourceNotFoundException(
                    "Department not found with ID: " + request.deptId()
                ));
            employee.setDepartment(department);
        }

        contractEmployeeMapper.updateEntityFromRequest(request, employee);
        ContractEmployee updated = contractEmployeeRepository.save(employee);
        return contractEmployeeMapper.toResponse(updated);
    }

    @Override
    public void deleteEmployee(Long empId) {
        if (!employeeRepository.existsById(empId)) {
            throw new ResourceNotFoundException(
                "Employee not found with ID: " + empId
            );
        }
        employeeRepository.deleteById(empId);
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeeResponse getEmployeeById(Long empId) {
        Employee employee = employeeRepository.findById(empId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Employee not found with ID: " + empId
            ));

        // Polymorphic response based on actual type (pattern matching)
        if (employee instanceof FullTimeEmployee fullTimeEmployee) {
            return fullTimeEmployeeMapper.toResponse(fullTimeEmployee);
        } else if (employee instanceof ContractEmployee contractEmployee) {
            return contractEmployeeMapper.toResponse(contractEmployee);
        }

        throw new IllegalStateException("Unknown employee type");
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeSummaryResponse> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
            .map(this::toSummaryResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeSummaryResponse> getEmployeesByDepartment(Long deptId) {
        List<Employee> employees = employeeRepository.findByDepartmentId(deptId);
        return employees.stream()
            .map(this::toSummaryResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeSummaryResponse> getEmployeesByType(EmployeeType employeeType) {
        Class<? extends Employee> clazz = employeeType == EmployeeType.FULL_TIME
            ? FullTimeEmployee.class
            : ContractEmployee.class;

        List<Employee> employees = employeeRepository.findByEmployeeType(clazz);
        return employees.stream()
            .map(this::toSummaryResponse)
            .toList();
    }

    /**
     * Helper method to convert Employee to EmployeeSummaryResponse
     */
    private EmployeeSummaryResponse toSummaryResponse(Employee employee) {
        return employeeMapper.toSummaryResponse(employee);
    }
}
