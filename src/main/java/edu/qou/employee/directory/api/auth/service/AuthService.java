package edu.qou.employee.directory.api.auth.service;

import edu.qou.employee.directory.api.auth.model.dto.AuthResponse;
import edu.qou.employee.directory.api.auth.model.dto.LoginRequest;
import edu.qou.employee.directory.api.auth.model.dto.RegisterRequest;

/**
 * Service interface for authentication operations.
 * Handles user login and registration.
 */
public interface AuthService {

    /**
     * Authenticates a user with email and password.
     * Generates and returns a JWT token upon successful authentication.
     *
     * @param request the login request containing email and password
     * @return authentication response with JWT token and user details
     */
    AuthResponse login(LoginRequest request);

    /**
     * Registers a new user in the system.
     * Assigns a default USER role to the new user.
     *
     * @param request the registration request with user details
     * @return authentication response with JWT token for the newly registered user
     */
    AuthResponse register(RegisterRequest request);
}
