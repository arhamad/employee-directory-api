package edu.qou.employee.directory.api.auth.service;

import edu.qou.employee.directory.api.auth.model.dto.RoleRequest;
import edu.qou.employee.directory.api.auth.model.dto.RoleResponse;

import java.util.List;

public interface RoleService {

    RoleResponse createRole(RoleRequest request);

    RoleResponse updateRole(Long roleId, RoleRequest request);

    void deleteRole(Long roleId);

    RoleResponse getRoleById(Long roleId);

    List<RoleResponse> getAllRoles();
}
