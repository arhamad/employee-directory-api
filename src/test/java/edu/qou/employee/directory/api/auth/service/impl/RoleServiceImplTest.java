package edu.qou.employee.directory.api.auth.service.impl;

import edu.qou.employee.directory.api.auth.model.dto.RoleRequest;
import edu.qou.employee.directory.api.auth.model.dto.RoleResponse;
import edu.qou.employee.directory.api.auth.model.entity.Role;
import edu.qou.employee.directory.api.auth.model.mapper.RoleMapper;
import edu.qou.employee.directory.api.auth.repository.RoleRepository;
import edu.qou.employee.directory.api.common.exception.DuplicateResourceException;
import edu.qou.employee.directory.api.common.exception.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

/**
 * Unit Test for RoleServiceImpl
 * Tests service layer with mocked dependencies (repository and mapper)
 * Demonstrates Mockito usage and exception handling
 */
@ExtendWith(MockitoExtension.class)
class RoleServiceImplTest {

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private RoleMapper roleMapper;

    @InjectMocks
    private RoleServiceImpl roleService;

    private RoleRequest roleRequest;
    private Role role;
    private RoleResponse roleResponse;

    @BeforeEach
    void setUp() {
        // Setup test data
        roleRequest = RoleRequest.builder()
                .name("ADMIN")
                .build();

        role = Role.builder()
                .id(1L)
                .name("ADMIN")
                .createdDate(LocalDateTime.now())
                .build();

        roleResponse = RoleResponse.builder()
                .id(1L)
                .name("ADMIN")
                .createdDate(LocalDateTime.now())
                .build();
    }

    @Test
    void shouldCreateRoleSuccessfully() {
        // Given
        when(roleRepository.existsByName(anyString())).thenReturn(false);
        when(roleRepository.save(any(Role.class))).thenReturn(role);
        when(roleMapper.toResponse(any(Role.class))).thenReturn(roleResponse);

        // When
        RoleResponse result = roleService.createRole(roleRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("ADMIN");
        assertThat(result.getId()).isEqualTo(1L);

        // Verify interactions
        verify(roleRepository).existsByName("ADMIN");
        verify(roleRepository).save(any(Role.class));
        verify(roleMapper).toResponse(any(Role.class));
    }

    @Test
    void shouldThrowExceptionWhenRoleNameExists() {
        // Given
        when(roleRepository.existsByName("ADMIN")).thenReturn(true);

        // When/Then
        assertThatThrownBy(() -> roleService.createRole(roleRequest))
                .isInstanceOf(DuplicateResourceException.class)
                .hasMessageContaining("Role already exists: ADMIN");

        // Verify repository was checked but save was never called
        verify(roleRepository).existsByName("ADMIN");
        verify(roleRepository, never()).save(any(Role.class));
        verify(roleMapper, never()).toResponse(any(Role.class));
    }

    @Test
    void shouldGetRoleById() {
        // Given
        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(roleMapper.toResponse(role)).thenReturn(roleResponse);

        // When
        RoleResponse result = roleService.getRoleById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("ADMIN");

        verify(roleRepository).findById(1L);
        verify(roleMapper).toResponse(role);
    }

    @Test
    void shouldThrowExceptionWhenRoleNotFound() {
        // Given
        when(roleRepository.findById(999L)).thenReturn(Optional.empty());

        // When/Then
        assertThatThrownBy(() -> roleService.getRoleById(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Role not found with id: 999");

        verify(roleRepository).findById(999L);
        verify(roleMapper, never()).toResponse(any(Role.class));
    }

    @Test
    void shouldUpdateRoleSuccessfully() {
        // Given
        RoleRequest updateRequest = RoleRequest.builder()
                .name("SUPER_ADMIN")
                .build();

        Role updatedRole = Role.builder()
                .id(1L)
                .name("SUPER_ADMIN")
                .build();

        RoleResponse updatedResponse = RoleResponse.builder()
                .id(1L)
                .name("SUPER_ADMIN")
                .build();

        when(roleRepository.findById(1L)).thenReturn(Optional.of(role));
        when(roleRepository.existsByName("SUPER_ADMIN")).thenReturn(false);
        when(roleRepository.save(any(Role.class))).thenReturn(updatedRole);
        when(roleMapper.toResponse(updatedRole)).thenReturn(updatedResponse);

        // When
        RoleResponse result = roleService.updateRole(1L, updateRequest);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("SUPER_ADMIN");

        verify(roleRepository).findById(1L);
        verify(roleRepository).existsByName("SUPER_ADMIN");
        verify(roleRepository).save(any(Role.class));
        verify(roleMapper).toResponse(any(Role.class));
    }

    @Test
    void shouldDeleteRole() {
        // Given
        when(roleRepository.existsById(1L)).thenReturn(true);
        doNothing().when(roleRepository).deleteById(1L);

        // When
        roleService.deleteRole(1L);

        // Then
        verify(roleRepository).existsById(1L);
        verify(roleRepository).deleteById(1L);
    }

    @Test
    void shouldThrowExceptionWhenDeletingNonExistentRole() {
        // Given
        when(roleRepository.existsById(999L)).thenReturn(false);

        // When/Then
        assertThatThrownBy(() -> roleService.deleteRole(999L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("Role not found with id: 999");

        verify(roleRepository).existsById(999L);
        verify(roleRepository, never()).deleteById(anyLong());
    }

    @Test
    void shouldGetAllRoles() {
        // Given
        Role role2 = Role.builder()
                .id(2L)
                .name("USER")
                .build();

        RoleResponse response2 = RoleResponse.builder()
                .id(2L)
                .name("USER")
                .build();

        List<Role> roles = Arrays.asList(role, role2);
        List<RoleResponse> responses = Arrays.asList(roleResponse, response2);

        when(roleRepository.findAll()).thenReturn(roles);
        when(roleMapper.toResponseList(roles)).thenReturn(responses);

        // When
        List<RoleResponse> result = roleService.getAllRoles();

        // Then
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getName()).isEqualTo("ADMIN");
        assertThat(result.get(1).getName()).isEqualTo("USER");

        verify(roleRepository).findAll();
        verify(roleMapper).toResponseList(roles);
    }
}
