package edu.qou.employee.directory.api.auth.model.mapper;

import edu.qou.employee.directory.api.auth.model.dto.RoleResponse;
import edu.qou.employee.directory.api.auth.model.entity.Role;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    RoleResponse toResponse(Role role);

    List<RoleResponse> toResponseList(List<Role> roles);
}
