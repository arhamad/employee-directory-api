package edu.qou.employee.directory.api.auth.model.mapper;

import edu.qou.employee.directory.api.auth.model.dto.UserResponse;
import edu.qou.employee.directory.api.auth.model.entity.Role;
import edu.qou.employee.directory.api.auth.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "roles", source = "roles", qualifiedByName = "extractRoleNames")
    UserResponse toResponse(User user);

    List<UserResponse> toResponseList(List<User> users);

    @Named("extractRoleNames")
    default List<String> extractRoleNames(List<Role> roles) {
        if (roles == null) {
            return List.of();
        }
        return roles.stream()
                .map(Role::getName)
                .collect(Collectors.toList());
    }
}
