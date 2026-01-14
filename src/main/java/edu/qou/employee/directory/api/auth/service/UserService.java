package edu.qou.employee.directory.api.auth.service;

import edu.qou.employee.directory.api.auth.model.dto.AssignRoleRequest;
import edu.qou.employee.directory.api.auth.model.dto.UserProfileUpdateRequest;
import edu.qou.employee.directory.api.auth.model.dto.UserRequest;
import edu.qou.employee.directory.api.auth.model.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(UserRequest request);

    UserResponse updateUser(Long userId, UserRequest request);

    void deleteUser(Long userId);

    UserResponse getUserById(Long userId);

    List<UserResponse> getAllUsers();

    UserResponse getCurrentUser();

    UserResponse updateCurrentUser(UserProfileUpdateRequest request);

    UserResponse assignRoles(Long userId, AssignRoleRequest request);
}
