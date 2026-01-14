package edu.qou.employee.directory.api.employee.model.enums;

import lombok.Getter;

/**
 * Employee type enumeration
 * Maps to employee_type discriminator column in database (CHAR(2))
 */
@Getter
public enum EmployeeType {
    FULL_TIME("FT", "Full Time Employee"),
    CONTRACT("CT", "Contract Employee");

    private final String code;
    private final String description;

    EmployeeType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * Convert database code to enum
     * @param code Database code (FT or CT)
     * @return Corresponding EmployeeType enum
     * @throws IllegalArgumentException if code is invalid
     */
    public static EmployeeType fromCode(String code) {
        for (EmployeeType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Invalid employee type code: " + code);
    }
}
