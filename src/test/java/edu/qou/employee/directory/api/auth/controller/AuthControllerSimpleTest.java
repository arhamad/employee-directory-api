package edu.qou.employee.directory.api.auth.controller;

import edu.qou.employee.directory.api.auth.model.dto.AuthResponse;
import edu.qou.employee.directory.api.auth.model.dto.LoginRequest;
import edu.qou.employee.directory.api.auth.service.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Simple Integration Test for AuthController
 * Tests controller methods directly without MockMvc
 * Works with any Spring Boot version
 */
@ExtendWith(MockitoExtension.class)
class AuthControllerSimpleTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    private LoginRequest loginRequest;
    private AuthResponse authResponse;

    @BeforeEach
    void setUp() {
        loginRequest = LoginRequest.builder()
                .email("admin@example.com")
                .password("password123")
                .build();

        authResponse = AuthResponse.builder()
                .token("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...")
                .email("admin@example.com")
                .roles(Arrays.asList("ADMIN", "USER"))
                .message("Login successful")
                .build();
    }

    @Test
    void shouldLoginSuccessfully() {
        // Given
        when(authService.login(any(LoginRequest.class))).thenReturn(authResponse);

        // When
        ResponseEntity<AuthResponse> response = authController.login(loginRequest);

        // Then
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getToken()).isEqualTo("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...");
        assertThat(response.getBody().getEmail()).isEqualTo("admin@example.com");
        assertThat(response.getBody().getRoles()).contains("ADMIN", "USER");
        assertThat(response.getBody().getMessage()).isEqualTo("Login successful");
    }

    @Test
    void shouldHandleInvalidCredentials() {
        // Given
        when(authService.login(any(LoginRequest.class)))
                .thenThrow(new org.springframework.security.authentication.BadCredentialsException("Invalid credentials"));

        // When/Then
        assertThatThrownBy(() -> authController.login(loginRequest))
                .isInstanceOf(org.springframework.security.authentication.BadCredentialsException.class)
                .hasMessageContaining("Invalid credentials");
    }
}
