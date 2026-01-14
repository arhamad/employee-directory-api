package edu.qou.employee.directory.api.auth.controller;

import edu.qou.employee.directory.api.auth.model.dto.RoleRequest;
import edu.qou.employee.directory.api.auth.model.dto.RoleResponse;
import edu.qou.employee.directory.api.auth.service.RoleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Simple Integration Test for RoleController
 * Tests controller methods directly without MockMvc
 * Works with any Spring Boot version
 *
 * Note: Security (@PreAuthorize) is NOT tested here
 * Security testing requires MockMvc or full Spring context
 */
@ExtendWith(MockitoExtension.class)
class RoleControllerSimpleTest {

    @Mock
    private RoleService roleService;

    @InjectMocks
    private RoleController roleController;

    private RoleRequest roleRequest;
    private RoleResponse roleResponse;

    @BeforeEach
    void setUp() {
        roleRequest = RoleRequest.builder()
                .name("MANAGER")
                .build();

        roleResponse = RoleResponse.builder()
                .id(1L)
                .name("MANAGER")
                .createdDate(LocalDateTime.now())
                .build();
    }

    @Test
    void shouldCreateRole() {
        // Given
        when(roleService.createRole(any(RoleRequest.class))).thenReturn(roleResponse);

        // When
        ResponseEntity<RoleResponse> response = roleController.createRole(roleRequest);

        // Then
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo(1L);
        assertThat(response.getBody().getName()).isEqualTo("MANAGER");
    }

    @Test
    void shouldGetRoleById() {
        // Given
        when(roleService.getRoleById(1L)).thenReturn(roleResponse);

        // When
        ResponseEntity<RoleResponse> response = roleController.getRoleById(1L);

        // Then
        assertThat(response.getStatusCode().value()).isEqualTo(200);
        assertThat(response.getBody()).isNotNull();
        assertThat(response.getBody().getId()).isEqualTo(1L);
        assertThat(response.getBody().getName()).isEqualTo("MANAGER");
    }
}
