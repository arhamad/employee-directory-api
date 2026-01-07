/* =============================================================
   EMPLOYEE DIRECTORY API - Sample Data (Development)
   This file populates the database with test data
   ============================================================= */

-- Insert sample departments
INSERT INTO departments (dept_id, dept_name, location)
VALUES (seq_dept.NEXTVAL, 'Engineering', 'Building A');

INSERT INTO departments (dept_id, dept_name, location)
VALUES (seq_dept.NEXTVAL, 'Human Resources', 'Building B');

INSERT INTO departments (dept_id, dept_name, location)
VALUES (seq_dept.NEXTVAL, 'Marketing', 'Building C');

INSERT INTO departments (dept_id, dept_name, location)
VALUES (seq_dept.NEXTVAL, 'Finance', 'Building D');

-- Insert full-time employees for Engineering department
INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'John', 'Doe', 'john.doe@example.com', '555-1001', DATE '2020-01-15', 1, 'FT');

INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
VALUES (seq_emp.CURRVAL, 75000.00, 20, 'Health, Dental, 401k');

INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'Jane', 'Smith', 'jane.smith@example.com', '555-1002', DATE '2019-03-10', 1, 'FT');

INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
VALUES (seq_emp.CURRVAL, 85000.00, 25, 'Health, Dental, Vision, 401k');

INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'Alice', 'Johnson', 'alice.johnson@example.com', '555-1003', DATE '2021-06-01', 1, 'FT');

INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
VALUES (seq_emp.CURRVAL, 70000.00, 18, 'Health, Dental');

-- Insert contract employee for Engineering
INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'Bob', 'Williams', 'bob.williams@example.com', '555-1004', DATE '2023-06-01', 1, 'CT');

INSERT INTO contract_employee (emp_id, hourly_rate, contract_start, contract_end, agency_name)
VALUES (seq_emp.CURRVAL, 45.00, DATE '2023-06-01', DATE '2024-06-01', 'TechStaff Inc');

-- Insert full-time employee for HR department
INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'Sarah', 'Brown', 'sarah.brown@example.com', '555-1005', DATE '2018-09-15', 2, 'FT');

INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
VALUES (seq_emp.CURRVAL, 65000.00, 22, 'Health, Dental, 401k');

-- Insert contract employee for HR
INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'Michael', 'Davis', 'michael.davis@example.com', '555-1006', DATE '2023-01-10', 2, 'CT');

INSERT INTO contract_employee (emp_id, hourly_rate, contract_start, contract_end, agency_name)
VALUES (seq_emp.CURRVAL, 40.00, DATE '2023-01-10', DATE '2024-01-10', 'HR Solutions LLC');

-- Insert full-time employee for Marketing
INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'Emily', 'Wilson', 'emily.wilson@example.com', '555-1007', DATE '2020-11-20', 3, 'FT');

INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
VALUES (seq_emp.CURRVAL, 72000.00, 21, 'Health, Dental, Vision, 401k');

-- Insert full-time employee for Finance
INSERT INTO employees (emp_id, first_name, last_name, email, phone, hire_date, dept_id, employee_type)
VALUES (seq_emp.NEXTVAL, 'David', 'Martinez', 'david.martinez@example.com', '555-1008', DATE '2017-04-05', 4, 'FT');

INSERT INTO full_time_employee (emp_id, annual_salary, vacation_days, benefits)
VALUES (seq_emp.CURRVAL, 90000.00, 25, 'Health, Dental, Vision, 401k, Car Allowance');

-- Insert sample projects
INSERT INTO projects (project_id, project_name, description, start_date, budget, status)
VALUES (seq_proj.NEXTVAL, 'Cloud Migration', 'Migrate infrastructure to AWS', DATE '2023-01-01', 500000.00, 'ACTIVE');

INSERT INTO projects (project_id, project_name, description, start_date, budget, status)
VALUES (seq_proj.NEXTVAL, 'Mobile App Development', 'Build iOS and Android apps', DATE '2023-03-15', 300000.00, 'ACTIVE');

INSERT INTO projects (project_id, project_name, description, start_date, budget, status)
VALUES (seq_proj.NEXTVAL, 'Database Migration', 'Migrate to cloud database', DATE '2023-05-01', 200000.00, 'ON_HOLD');

INSERT INTO projects (project_id, project_name, description, start_date, budget, status)
VALUES (seq_proj.NEXTVAL, 'Website Redesign', 'Redesign company website', DATE '2022-06-01', 150000.00, 'COMPLETED');

-- Assign employees to projects
-- John Doe (emp_id=1) as lead on Cloud Migration (project_id=1)
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
VALUES (1, 1, DATE '2023-01-05', 'Lead Backend Developer', 160, 'Y');

-- Jane Smith (emp_id=2) on Cloud Migration (project_id=1)
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
VALUES (2, 1, DATE '2023-01-05', 'Frontend Developer', 120, 'N');

-- Jane Smith (emp_id=2) as lead on Mobile App Development (project_id=2)
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
VALUES (2, 2, DATE '2023-03-20', 'Lead Mobile Developer', 160, 'Y');

-- Alice Johnson (emp_id=3) on Mobile App Development (project_id=2)
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
VALUES (3, 2, DATE '2023-03-20', 'Mobile Developer', 140, 'N');

-- Bob Williams (emp_id=4) on Mobile App Development (project_id=2)
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
VALUES (4, 2, DATE '2023-06-15', 'QA Tester', 80, 'N');

-- Emily Wilson (emp_id=7) as lead on Website Redesign (project_id=4)
INSERT INTO employee_projects (emp_id, project_id, assignment_date, role, hours_allocated, is_lead)
VALUES (7, 4, DATE '2022-06-05', 'Lead Designer', 160, 'Y');

/* -------------------- END OF SAMPLE DATA -------------------- */
