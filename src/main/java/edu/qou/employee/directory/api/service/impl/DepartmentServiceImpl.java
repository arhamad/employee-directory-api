package edu.qou.employee.directory.api.service.impl;

import edu.qou.employee.directory.api.model.dto.request.DepartmentRequest;
import edu.qou.employee.directory.api.model.dto.response.DepartmentResponse;
import edu.qou.employee.directory.api.model.dto.response.DepartmentSummaryResponse;
import edu.qou.employee.directory.api.exception.DuplicateResourceException;
import edu.qou.employee.directory.api.exception.ResourceNotFoundException;
import edu.qou.employee.directory.api.model.mapper.DepartmentMapper;
import edu.qou.employee.directory.api.model.entity.Department;
import edu.qou.employee.directory.api.repository.DepartmentRepository;
import edu.qou.employee.directory.api.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of DepartmentService
 * Handles department business logic with transaction management
 */
@Service
@Transactional
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public DepartmentResponse createDepartment(DepartmentRequest request) {
        // Check for duplicate department name
        if (departmentRepository.existsByDeptName(request.deptName())) {
            throw new DuplicateResourceException(
                "Department with name '" + request.deptName() + "' already exists"
            );
        }

        Department department = departmentMapper.toEntity(request);
        Department saved = departmentRepository.save(department);
        return departmentMapper.toResponse(saved);
    }

    @Override
    public DepartmentResponse updateDepartment(Long deptId, DepartmentRequest request) {
        Department department = departmentRepository.findById(deptId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Department not found with ID: " + deptId
            ));

        // Check if new name conflicts with existing department
        if (!department.getDeptName().equals(request.deptName())
            && departmentRepository.existsByDeptName(request.deptName())) {
            throw new DuplicateResourceException(
                "Department with name '" + request.deptName() + "' already exists"
            );
        }

        departmentMapper.updateEntityFromRequest(request, department);
        Department updated = departmentRepository.save(department);
        return departmentMapper.toResponse(updated);
    }

    @Override
    public void deleteDepartment(Long deptId) {
        if (!departmentRepository.existsById(deptId)) {
            throw new ResourceNotFoundException(
                "Department not found with ID: " + deptId
            );
        }
        departmentRepository.deleteById(deptId);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long deptId) {
        Department department = departmentRepository.findById(deptId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Department not found with ID: " + deptId
            ));
        return departmentMapper.toResponse(department);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentSummaryResponse> getAllDepartments() {
        List<Department> departments = departmentRepository.findAll();
        return departmentMapper.toSummaryResponseList(departments);
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentByName(String deptName) {
        Department department = departmentRepository.findByDeptName(deptName)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Department not found with name: " + deptName
            ));
        return departmentMapper.toResponse(department);
    }
}
