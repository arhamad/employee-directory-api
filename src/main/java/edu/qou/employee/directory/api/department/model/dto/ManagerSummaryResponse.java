package edu.qou.employee.directory.api.department.model.dto;

/**
 * Summary response DTO for department manager
 * Contains minimal user information for display purposes
 */
public record ManagerSummaryResponse(
        Long userId,
        String firstName,
        String lastName,
        String email
) {
    public String getFullName() {
        return firstName + " " + lastName;
    }
}
