/* =============================================================
   Flyway Migration V5: Add Audit Columns to Existing Tables
   Add created_date, last_modified_date, created_by, last_modified_by
   to departments, employees, projects, and employee_projects
   ============================================================= */

-- Add audit columns to departments
ALTER TABLE departments ADD (
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) DEFAULT 'SYSTEM' NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Update created_date column type to TIMESTAMP (currently using default SYSDATE)
-- Oracle doesn't allow direct modification, so we need to be careful here
-- The existing created_date column should already exist from V1

-- Add audit columns to employees
ALTER TABLE employees ADD (
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) DEFAULT 'SYSTEM' NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Add audit columns to full_time_employee
ALTER TABLE full_time_employee ADD (
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) DEFAULT 'SYSTEM' NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Add audit columns to contract_employee
ALTER TABLE contract_employee ADD (
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) DEFAULT 'SYSTEM' NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Add audit columns to projects
ALTER TABLE projects ADD (
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) DEFAULT 'SYSTEM' NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Add audit columns to employee_projects
ALTER TABLE employee_projects ADD (
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) DEFAULT 'SYSTEM' NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Backfill existing data with SYSTEM as creator (where created_by is NULL)
UPDATE departments SET created_by = 'SYSTEM' WHERE created_by IS NULL;
UPDATE employees SET created_by = 'SYSTEM' WHERE created_by IS NULL;
UPDATE full_time_employee SET created_by = 'SYSTEM' WHERE created_by IS NULL;
UPDATE contract_employee SET created_by = 'SYSTEM' WHERE created_by IS NULL;
UPDATE projects SET created_by = 'SYSTEM' WHERE created_by IS NULL;
UPDATE employee_projects SET created_by = 'SYSTEM' WHERE created_by IS NULL;

COMMIT;
