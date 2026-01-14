package edu.qou.employee.directory.api.auth.service;

import edu.qou.employee.directory.api.auth.model.entity.User;
import edu.qou.employee.directory.api.department.model.entity.Department;
import edu.qou.employee.directory.api.department.repository.DepartmentRepository;
import edu.qou.employee.directory.api.employee.model.entity.Employee;
import edu.qou.employee.directory.api.employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
@RequiredArgsConstructor
public class UserSecurityService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public boolean isCurrentUser(Long userId) {
        if (userId == null) {
            return false;
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return false;
        }

        User currentUser = (User) auth.getPrincipal();
        return currentUser != null && currentUser.getId() != null && currentUser.getId().equals(userId);
    }

    public boolean canManageDepartment(Long deptId) {
        if (deptId == null) {
            return false;
        }

        // HR and ADMIN can manage any department
        if (hasAnyRole("HR", "ADMIN")) {
            return true;
        }

        // Check if current user is the manager of this specific department
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return false;
        }

        return departmentRepository.findById(deptId)
                .map(Department::getManager)
                .filter(manager -> manager.getId().equals(currentUser.getId()))
                .isPresent();
    }

    public boolean canAccessDepartment(Long deptId) {
        if (deptId == null) {
            return false;
        }

        // HR, ADMIN, and any MANAGER can view department details
        if (hasAnyRole("MANAGER", "HR", "ADMIN")) {
            return true;
        }

        // Regular employees can view their own department
        // Check if user is an employee in this department
        User currentUser = getCurrentUser();
        if (currentUser == null) {
            return false;
        }

        // Check if any employee with matching email belongs to this department
        return employeeRepository.findByEmail(currentUser.getEmail())
                .filter(emp -> emp.getDepartment() != null && emp.getDepartment().getDeptId().equals(deptId))
                .isPresent();
    }

    public boolean canUpdateEmployee(Long empId) {
        if (empId == null) {
            return false;
        }

        // HR and ADMIN can update any employee
        if (hasAnyRole("HR", "ADMIN")) {
            return true;
        }

        // MANAGER can only update employees in their managed department
        if (hasAnyRole("MANAGER")) {
            User currentUser = getCurrentUser();
            if (currentUser == null) {
                return false;
            }

            // Find the employee and check if current user manages their department
            return employeeRepository.findById(empId)
                    .map(Employee::getDepartment)
                    .filter(dept -> dept.getManager() != null)
                    .filter(dept -> dept.getManager().getId().equals(currentUser.getId()))
                    .isPresent();
        }

        return false;
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            return null;
        }
        return (User) auth.getPrincipal();
    }

    private boolean hasAnyRole(String... roles) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            return false;
        }

        return auth.getAuthorities().stream()
                .anyMatch(grantedAuthority ->
                    Arrays.stream(roles).anyMatch(role ->
                        grantedAuthority.getAuthority().equals("ROLE_" + role)
                    )
                );
    }
}
