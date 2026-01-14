package edu.qou.employee.directory.api.project.model.enums;

import lombok.Getter;

/**
 * Project status enumeration
 * Maps to status column in projects table
 */
@Getter
public enum ProjectStatus {
    ACTIVE("Active"),
    COMPLETED("Completed"),
    ON_HOLD("On Hold");

    private final String displayName;

    ProjectStatus(String displayName) {
        this.displayName = displayName;
    }
}
