package edu.qou.employee.directory.api.project.service.impl;

import edu.qou.employee.directory.api.project.model.dto.EmployeeProjectAssignmentRequest;
import edu.qou.employee.directory.api.project.model.dto.EmployeeProjectResponse;
import edu.qou.employee.directory.api.common.exception.DuplicateResourceException;
import edu.qou.employee.directory.api.common.exception.ResourceNotFoundException;
import edu.qou.employee.directory.api.project.model.mapper.EmployeeProjectMapper;
import edu.qou.employee.directory.api.project.model.composite.EmployeeProjectId;
import edu.qou.employee.directory.api.employee.model.entity.Employee;
import edu.qou.employee.directory.api.project.model.entity.EmployeeProject;
import edu.qou.employee.directory.api.project.model.entity.Project;
import edu.qou.employee.directory.api.project.repository.EmployeeProjectRepository;
import edu.qou.employee.directory.api.employee.repository.EmployeeRepository;
import edu.qou.employee.directory.api.project.repository.ProjectRepository;
import edu.qou.employee.directory.api.project.service.EmployeeProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementation of EmployeeProjectService
 * Handles employee-project assignment business logic
 */
@Service
@Transactional
@RequiredArgsConstructor
public class EmployeeProjectServiceImpl implements EmployeeProjectService {

    private final EmployeeProjectRepository employeeProjectRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final EmployeeProjectMapper employeeProjectMapper;

    @Override
    public EmployeeProjectResponse assignEmployeeToProject(EmployeeProjectAssignmentRequest request) {
        // Check if assignment already exists
        if (employeeProjectRepository.existsByEmployee_EmpIdAndProject_ProjectId(
            request.empId(), request.projectId())) {
            throw new DuplicateResourceException(
                "Employee " + request.empId() + " is already assigned to project " + request.projectId()
            );
        }

        // Fetch and validate employee
        Employee employee = employeeRepository.findById(request.empId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Employee not found with ID: " + request.empId()
            ));

        // Fetch and validate project
        Project project = projectRepository.findById(request.projectId())
            .orElseThrow(() -> new ResourceNotFoundException(
                "Project not found with ID: " + request.projectId()
            ));

        // Create entity with composite key
        EmployeeProject employeeProject = employeeProjectMapper.toEntity(request);

        // Set composite key (@EmbeddedId)
        EmployeeProjectId id = new EmployeeProjectId(request.empId(), request.projectId());
        employeeProject.setId(id);

        // Set entity relationships
        employeeProject.setEmployee(employee);
        employeeProject.setProject(project);

        EmployeeProject saved = employeeProjectRepository.save(employeeProject);
        return employeeProjectMapper.toResponse(saved);
    }

    @Override
    public EmployeeProjectResponse updateAssignment(EmployeeProjectAssignmentRequest request) {
        // Create composite key with correct field names (empId, projectId)
        EmployeeProjectId id = new EmployeeProjectId(request.empId(), request.projectId());

        EmployeeProject employeeProject = employeeProjectRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Assignment not found for employee " + request.empId() + " and project " + request.projectId()
            ));

        // Update fields (employee and project references remain the same)
        // Both DTO and entity use Boolean, no conversion needed
        employeeProject.setAssignmentDate(request.assignmentDate());
        employeeProject.setRole(request.role());
        employeeProject.setHoursAllocated(request.hoursAllocated());
        employeeProject.setIsLead(request.isLead());

        EmployeeProject updated = employeeProjectRepository.save(employeeProject);
        return employeeProjectMapper.toResponse(updated);
    }

    @Override
    public void removeEmployeeFromProject(Long empId, Long projectId) {
        EmployeeProjectId id = new EmployeeProjectId(empId, projectId);

        if (!employeeProjectRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                "Assignment not found for employee " + empId + " and project " + projectId
            );
        }

        employeeProjectRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeProjectResponse> getProjectsByEmployee(Long empId) {
        List<EmployeeProject> assignments = employeeProjectRepository.findByEmployee_EmpId(empId);
        return assignments.stream()
            .map(employeeProjectMapper::toResponse)
            .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeProjectResponse> getEmployeesByProject(Long projectId) {
        List<EmployeeProject> assignments = employeeProjectRepository.findByProject_ProjectId(projectId);
        return assignments.stream()
            .map(employeeProjectMapper::toResponse)
            .toList();
    }
}
