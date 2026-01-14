package edu.qou.employee.directory.api.auth.controller;

import edu.qou.employee.directory.api.auth.model.dto.UserProfileUpdateRequest;
import edu.qou.employee.directory.api.auth.model.dto.UserResponse;
import edu.qou.employee.directory.api.auth.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Simple Integration Test for UserController
 * Tests controller methods directly without MockMvc
 * Works with any Spring Boot version
 *
 * Note: Authentication context is NOT tested here
 * Security testing requires MockMvc or full Spring context
 */
@ExtendWith(MockitoExtension.class)
class UserControllerSimpleTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    private UserResponse userResponse;
    private UserProfileUpdateRequest updateRequest;

    @BeforeEach
    void setUp() {
        userResponse = UserResponse.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .email("john.doe@example.com")
                .enabled(true)
                .accountLocked(false)
                .roles(Arrays.asList("USER", "ADMIN"))
                .createdDate(LocalDateTime.now())
                .build();

        updateRequest = UserProfileUpdateRequest.builder()
                .firstName("Jane")
                .lastName("Smith")
                .password("newpassword123")
                .build();
    }

    @Test
    void shouldGetCurrentUserProfile() {
        // Given
        when(userService.getCurrentUser()).thenReturn(userResponse);

        // When
        ResponseEntity<UserResponse> response = userController.getCurrentUser();

        // Then
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo(1L);
        assertThat(response.getBody().getFirstName()).isEqualTo("John");
        assertThat(response.getBody().getLastName()).isEqualTo("Doe");
        assertThat(response.getBody().getEmail()).isEqualTo("john.doe@example.com");
        assertThat(response.getBody().isEnabled()).isTrue();
        assertThat(response.getBody().getRoles()).contains("USER", "ADMIN");
    }

    @Test
    void shouldUpdateCurrentUserProfile() {
        // Given
        UserResponse updatedResponse = UserResponse.builder()
                .id(1L)
                .firstName("Jane")
                .lastName("Smith")
                .email("john.doe@example.com")
                .enabled(true)
                .accountLocked(false)
                .roles(Arrays.asList("USER"))
                .build();

        when(userService.updateCurrentUser(any(UserProfileUpdateRequest.class)))
                .thenReturn(updatedResponse);

        // When
        ResponseEntity<UserResponse> response = userController.updateCurrentUser(updateRequest);

        // Then
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getFirstName()).isEqualTo("Jane");
        assertThat(response.getBody().getLastName()).isEqualTo("Smith");
        assertThat(response.getBody().getEmail()).isEqualTo("john.doe@example.com");
    }
}
