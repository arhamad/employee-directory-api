package edu.qou.employee.directory.api.auth.model.mapper;

import edu.qou.employee.directory.api.auth.model.dto.RoleResponse;
import edu.qou.employee.directory.api.auth.model.entity.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Unit Test for RoleMapper
 * Tests MapStruct mapping from Role entity to RoleResponse DTO
 */
@SpringBootTest(classes = {RoleMapperImpl.class})
@ActiveProfiles("test")
class RoleMapperTest {

    @Autowired
    private RoleMapper roleMapper;

    @Test
    void shouldMapRoleToRoleResponse() {
        // Given
        LocalDateTime now = LocalDateTime.now();
        Role role = Role.builder()
                .id(1L)
                .name("ADMIN")
                .createdDate(now)
                .build();

        // When
        RoleResponse response = roleMapper.toResponse(role);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("ADMIN");
        assertThat(response.getCreatedDate()).isEqualTo(now);
    }

    @Test
    void shouldMapRoleListToRoleResponseList() {
        // Given
        LocalDateTime now = LocalDateTime.now();
        Role role1 = Role.builder()
                .id(1L)
                .name("ADMIN")
                .createdDate(now)
                .build();

        Role role2 = Role.builder()
                .id(2L)
                .name("USER")
                .createdDate(now.plusMinutes(5))
                .build();

        List<Role> roles = Arrays.asList(role1, role2);

        // When
        List<RoleResponse> responses = roleMapper.toResponseList(roles);

        // Then
        assertThat(responses).isNotNull();
        assertThat(responses).hasSize(2);

        // Verify first role
        assertThat(responses.get(0).getId()).isEqualTo(1L);
        assertThat(responses.get(0).getName()).isEqualTo("ADMIN");
        assertThat(responses.get(0).getCreatedDate()).isEqualTo(now);

        // Verify second role
        assertThat(responses.get(1).getId()).isEqualTo(2L);
        assertThat(responses.get(1).getName()).isEqualTo("USER");
        assertThat(responses.get(1).getCreatedDate()).isEqualTo(now.plusMinutes(5));
    }

    @Test
    void shouldHandleNullRole() {
        // Given
        Role role = null;

        // When
        RoleResponse response = roleMapper.toResponse(role);

        // Then
        assertThat(response).isNull();
    }
}
