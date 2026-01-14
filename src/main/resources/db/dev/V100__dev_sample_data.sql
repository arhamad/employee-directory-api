/* =============================================================
   Flyway Migration V100: Development Sample Data
   Creates realistic test data for all tables
   NOTE: This file is only used in development environment
   ============================================================= */

-- =====================================================
-- 1. CREATE TEST USERS
-- =====================================================
-- Password for all test users: "password123"
-- BCrypt hash: $2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6

-- HR Manager
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Sarah', 'Johnson', 'sarah.johnson@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- IT Manager
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Michael', 'Chen', 'michael.chen@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- Finance Manager
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Emily', 'Davis', 'emily.davis@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- Marketing Manager
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'David', 'Wilson', 'david.wilson@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- Regular Employees
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'James', 'Martinez', 'james.martinez@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Lisa', 'Anderson', 'lisa.anderson@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Robert', 'Taylor', 'robert.taylor@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Jennifer', 'Brown', 'jennifer.brown@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Christopher', 'White', 'christopher.white@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Amanda', 'Garcia', 'amanda.garcia@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- Disabled User (for testing)
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Disabled', 'User', 'disabled.user@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'N', 'N', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- Locked User (for testing)
INSERT INTO users (
    user_id, first_name, last_name, email, password,
    account_locked, enabled, created_date, created_by
) VALUES (
    user_seq.NEXTVAL, 'Locked', 'User', 'locked.user@company.com',
    '$2a$10$OXPEbljOlBAREVKP5fnVGuUaDtK6wiMn836yuZVcC8BP8POIevQw6',
    'Y', 'Y', CURRENT_TIMESTAMP, 'SYSTEM'
);

-- =====================================================
-- 2. ASSIGN ROLES TO USERS
-- =====================================================

-- Sarah Johnson: HR + MANAGER
INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id FROM users u, roles r
WHERE u.email = 'sarah.johnson@company.com' AND r.name = 'HR';

INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id FROM users u, roles r
WHERE u.email = 'sarah.johnson@company.com' AND r.name = 'MANAGER';

-- Michael Chen: MANAGER
INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id FROM users u, roles r
WHERE u.email = 'michael.chen@company.com' AND r.name = 'MANAGER';

-- Emily Davis: MANAGER
INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id FROM users u, roles r
WHERE u.email = 'emily.davis@company.com' AND r.name = 'MANAGER';

-- David Wilson: MANAGER
INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id FROM users u, roles r
WHERE u.email = 'david.wilson@company.com' AND r.name = 'MANAGER';

-- Regular employees: USER role
INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id FROM users u, roles r
WHERE u.email IN (
    'james.martinez@company.com',
    'lisa.anderson@company.com',
    'robert.taylor@company.com',
    'jennifer.brown@company.com',
    'christopher.white@company.com',
    'amanda.garcia@company.com',
    'disabled.user@company.com',
    'locked.user@company.com'
) AND r.name = 'USER';

-- =====================================================
-- 3. CREATE DEPARTMENTS
-- =====================================================

-- IT Department (Michael Chen as manager)
INSERT INTO departments (dept_id, dept_name, location, employee_count, created_date, manager_id)
SELECT seq_dept.NEXTVAL, 'Information Technology', 'Building A - Floor 3', 0, SYSDATE, u.user_id
FROM users u WHERE u.email = 'michael.chen@company.com';

-- HR Department (Sarah Johnson as manager)
INSERT INTO departments (dept_id, dept_name, location, employee_count, created_date, manager_id)
SELECT seq_dept.NEXTVAL, 'Human Resources', 'Building A - Floor 1', 0, SYSDATE, u.user_id
FROM users u WHERE u.email = 'sarah.johnson@company.com';

-- Finance Department (Emily Davis as manager)
INSERT INTO departments (dept_id, dept_name, location, employee_count, created_date, manager_id)
SELECT seq_dept.NEXTVAL, 'Finance', 'Building B - Floor 2', 0, SYSDATE, u.user_id
FROM users u WHERE u.email = 'emily.davis@company.com';

-- Marketing Department (David Wilson as manager)
INSERT INTO departments (dept_id, dept_name, location, employee_count, created_date, manager_id)
SELECT seq_dept.NEXTVAL, 'Marketing', 'Building C - Floor 1', 0, SYSDATE, u.user_id
FROM users u WHERE u.email = 'david.wilson@company.com';

-- =====================================================
-- 4. CREATE EMPLOYEES
-- =====================================================

-- Full-Time Employees in IT
INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Michael', 'Chen', 'michael.chen@company.com',
    '+1-555-0101', DATE '2020-01-15',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Information Technology';

INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'James', 'Martinez', 'james.martinez@company.com',
    '+1-555-0102', DATE '2021-03-20',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Information Technology';

INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Christopher', 'White', 'christopher.white@company.com',
    '+1-555-0103', DATE '2021-06-10',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Information Technology';

-- Full-Time Employees in HR
INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Sarah', 'Johnson', 'sarah.johnson@company.com',
    '+1-555-0201', DATE '2019-05-01',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Human Resources';

INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Lisa', 'Anderson', 'lisa.anderson@company.com',
    '+1-555-0202', DATE '2022-01-10',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Human Resources';

-- Full-Time Employees in Finance
INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Emily', 'Davis', 'emily.davis@company.com',
    '+1-555-0301', DATE '2020-08-15',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Finance';

INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Robert', 'Taylor', 'robert.taylor@company.com',
    '+1-555-0302', DATE '2021-09-01',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Finance';

-- Full-Time Employees in Marketing
INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'David', 'Wilson', 'david.wilson@company.com',
    '+1-555-0401', DATE '2019-11-20',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Marketing';

INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Jennifer', 'Brown', 'jennifer.brown@company.com',
    '+1-555-0402', DATE '2022-02-14',
    d.dept_id, 'FT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Marketing';

-- Contract Employees in IT
INSERT INTO employees (
    emp_id, first_name, last_name, email, phone, hire_date,
    dept_id, employee_type, department_name, project_count
)
SELECT
    seq_emp.NEXTVAL, 'Amanda', 'Garcia', 'amanda.garcia@company.com',
    '+1-555-0104', DATE '2023-01-10',
    d.dept_id, 'CT', d.dept_name, 0
FROM departments d WHERE d.dept_name = 'Information Technology';

-- =====================================================
-- 5. ADD FULL-TIME EMPLOYEE DETAILS
-- =====================================================

-- Michael Chen (IT Manager)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 120000.00, 25, 'Health Insurance, 401k Matching, Stock Options'
FROM employees e WHERE e.email = 'michael.chen@company.com';

-- James Martinez (IT Developer)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 95000.00, 20, 'Health Insurance, 401k Matching'
FROM employees e WHERE e.email = 'james.martinez@company.com';

-- Christopher White (IT Developer)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 90000.00, 20, 'Health Insurance, 401k Matching'
FROM employees e WHERE e.email = 'christopher.white@company.com';

-- Sarah Johnson (HR Manager)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 105000.00, 22, 'Health Insurance, 401k Matching, Tuition Reimbursement'
FROM employees e WHERE e.email = 'sarah.johnson@company.com';

-- Lisa Anderson (HR Specialist)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 68000.00, 18, 'Health Insurance, 401k Matching'
FROM employees e WHERE e.email = 'lisa.anderson@company.com';

-- Emily Davis (Finance Manager)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 115000.00, 23, 'Health Insurance, 401k Matching, Stock Options'
FROM employees e WHERE e.email = 'emily.davis@company.com';

-- Robert Taylor (Financial Analyst)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 78000.00, 18, 'Health Insurance, 401k Matching'
FROM employees e WHERE e.email = 'robert.taylor@company.com';

-- David Wilson (Marketing Manager)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 110000.00, 22, 'Health Insurance, 401k Matching, Car Allowance'
FROM employees e WHERE e.email = 'david.wilson@company.com';

-- Jennifer Brown (Marketing Specialist)
INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
SELECT e.emp_id, 72000.00, 18, 'Health Insurance, 401k Matching'
FROM employees e WHERE e.email = 'jennifer.brown@company.com';

-- =====================================================
-- 6. ADD CONTRACT EMPLOYEE DETAILS
-- =====================================================

-- Amanda Garcia (Contract IT Developer)
INSERT INTO contract_employee (emp_id, hourly_rate, contract_start, contract_end, agency_name)
SELECT e.emp_id, 65.00, DATE '2023-01-10', DATE '2024-01-09', 'TechStaff Solutions'
FROM employees e WHERE e.email = 'amanda.garcia@company.com';

-- =====================================================
-- 7. CREATE PROJECTS
-- =====================================================

-- Active Projects
INSERT INTO projects (
    project_id, project_name, description, start_date,
    budget, status, employee_count
) VALUES (
    seq_proj.NEXTVAL,
    'Website Redesign',
    'Complete redesign of company website with modern UI/UX and responsive design',
    DATE '2023-06-01',
    150000.00,
    'ACTIVE',
    0
);

INSERT INTO projects (
    project_id, project_name, description, start_date,
    budget, status, employee_count
) VALUES (
    seq_proj.NEXTVAL,
    'ERP System Implementation',
    'Deploy and integrate new enterprise resource planning system across all departments',
    DATE '2023-07-15',
    500000.00,
    'ACTIVE',
    0
);

INSERT INTO projects (
    project_id, project_name, description, start_date,
    budget, status, employee_count
) VALUES (
    seq_proj.NEXTVAL,
    'Mobile App Development',
    'Develop cross-platform mobile application for customer engagement',
    DATE '2023-08-01',
    250000.00,
    'ACTIVE',
    0
);

-- Completed Projects
INSERT INTO projects (
    project_id, project_name, description, start_date,
    budget, status, employee_count
) VALUES (
    seq_proj.NEXTVAL,
    'Data Migration',
    'Migrate legacy data to new cloud-based system',
    DATE '2022-01-15',
    80000.00,
    'COMPLETED',
    0
);

-- On Hold Projects
INSERT INTO projects (
    project_id, project_name, description, start_date,
    budget, status, employee_count
) VALUES (
    seq_proj.NEXTVAL,
    'AI Chatbot Integration',
    'Integrate AI-powered chatbot for customer support',
    DATE '2023-05-01',
    120000.00,
    'ON_HOLD',
    0
);

-- =====================================================
-- 8. ASSIGN EMPLOYEES TO PROJECTS
-- =====================================================

-- Website Redesign Project Assignments
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-06-01', 'Lead Developer', 160, 'Y'
FROM employees e, projects p
WHERE e.email = 'james.martinez@company.com' AND p.project_name = 'Website Redesign';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-06-01', 'Frontend Developer', 120, 'N'
FROM employees e, projects p
WHERE e.email = 'amanda.garcia@company.com' AND p.project_name = 'Website Redesign';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-06-15', 'Marketing Coordinator', 80, 'N'
FROM employees e, projects p
WHERE e.email = 'jennifer.brown@company.com' AND p.project_name = 'Website Redesign';

-- ERP System Implementation Project Assignments
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-07-15', 'Project Lead', 200, 'Y'
FROM employees e, projects p
WHERE e.email = 'michael.chen@company.com' AND p.project_name = 'ERP System Implementation';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-07-15', 'Systems Analyst', 160, 'N'
FROM employees e, projects p
WHERE e.email = 'christopher.white@company.com' AND p.project_name = 'ERP System Implementation';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-07-15', 'Financial Analyst', 100, 'N'
FROM employees e, projects p
WHERE e.email = 'robert.taylor@company.com' AND p.project_name = 'ERP System Implementation';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-07-20', 'HR Liaison', 60, 'N'
FROM employees e, projects p
WHERE e.email = 'lisa.anderson@company.com' AND p.project_name = 'ERP System Implementation';

-- Mobile App Development Project Assignments
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-08-01', 'Lead Developer', 180, 'Y'
FROM employees e, projects p
WHERE e.email = 'christopher.white@company.com' AND p.project_name = 'Mobile App Development';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-08-01', 'Backend Developer', 140, 'N'
FROM employees e, projects p
WHERE e.email = 'james.martinez@company.com' AND p.project_name = 'Mobile App Development';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-08-10', 'Marketing Manager', 80, 'N'
FROM employees e, projects p
WHERE e.email = 'david.wilson@company.com' AND p.project_name = 'Mobile App Development';

-- Data Migration (Completed) Project Assignments
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2022-01-15', 'Lead Developer', 200, 'Y'
FROM employees e, projects p
WHERE e.email = 'michael.chen@company.com' AND p.project_name = 'Data Migration';

INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2022-01-15', 'Database Specialist', 180, 'N'
FROM employees e, projects p
WHERE e.email = 'james.martinez@company.com' AND p.project_name = 'Data Migration';

-- AI Chatbot Integration (On Hold) Project Assignments
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
SELECT e.emp_id, p.project_id, DATE '2023-05-01', 'AI Specialist', 120, 'Y'
FROM employees e, projects p
WHERE e.email = 'amanda.garcia@company.com' AND p.project_name = 'AI Chatbot Integration';

-- =====================================================
-- 9. UPDATE COUNTERS (employee_count, project_count)
-- =====================================================

-- Update department employee counts
UPDATE departments d
SET employee_count = (
    SELECT COUNT(*) FROM employees e WHERE e.dept_id = d.dept_id
);

-- Update project employee counts
UPDATE projects p
SET employee_count = (
    SELECT COUNT(*) FROM employee_projects ep WHERE ep.project_id = p.project_id
);

-- Update employee project counts
UPDATE employees e
SET project_count = (
    SELECT COUNT(*) FROM employee_projects ep WHERE ep.emp_id = e.emp_id
);

-- Commit all changes
COMMIT;

-- =====================================================
-- SUMMARY OF CREATED DATA:
-- =====================================================
-- Users: 12 (1 admin + 4 managers + 6 regular employees + 1 disabled + 1 locked)
-- Roles: 4 (ADMIN, HR, MANAGER, USER) - from V4 migration
-- Departments: 4 (IT, HR, Finance, Marketing)
-- Employees: 10 (9 full-time + 1 contract)
-- Projects: 5 (3 active + 1 completed + 1 on hold)
-- Employee-Project Assignments: 14 assignments
--
-- Test Credentials:
-- - Admin: arhamad@qou.edu / password123
-- - HR Manager: sarah.johnson@company.com / password123
-- - IT Manager: michael.chen@company.com / password123
-- - Finance Manager: emily.davis@company.com / password123
-- - Marketing Manager: david.wilson@company.com / password123
-- - Regular Employee: james.martinez@company.com / password123
-- =====================================================
