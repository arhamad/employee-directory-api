/* =============================================================
   EMPLOYEE DIRECTORY API - Database Schema
   Spring Boot Application with Oracle Database
   ============================================================= */

/* -------------------- SEQUENCES -------------------- */

-- Department Sequence
DROP SEQUENCE seq_dept;
CREATE SEQUENCE seq_dept START WITH 1 INCREMENT BY 1;

-- Employee Sequence
DROP SEQUENCE seq_emp;
CREATE SEQUENCE seq_emp START WITH 1 INCREMENT BY 1;

-- Project Sequence
DROP SEQUENCE seq_proj;
CREATE SEQUENCE seq_proj START WITH 1 INCREMENT BY 1;

/* -------------------- TABLES -------------------- */

/* DEPARTMENTS TABLE with denormalized employee_count */
DROP TABLE departments CASCADE CONSTRAINTS;
CREATE TABLE departments (
    dept_id NUMBER PRIMARY KEY,
    dept_name VARCHAR2(100) UNIQUE NOT NULL,
    location VARCHAR2(100),
    employee_count NUMBER DEFAULT 0,  -- DENORMALIZED: Updated by trigger
    created_date DATE DEFAULT SYSDATE
);

/* EMPLOYEES TABLE (Superclass for JOINED Inheritance) */
DROP TABLE employees CASCADE CONSTRAINTS;
CREATE TABLE employees (
    emp_id NUMBER PRIMARY KEY,
    first_name VARCHAR2(50) NOT NULL,
    last_name VARCHAR2(50) NOT NULL,
    email VARCHAR2(100) UNIQUE NOT NULL,
    phone VARCHAR2(20),
    hire_date DATE NOT NULL,
    dept_id NUMBER NOT NULL,
    employee_type VARCHAR2(2) CHECK (employee_type IN ('FT','CT')),  -- FT=FullTime, CT=Contract

    -- DENORMALIZED: Department name cached here (read-only in JPA)
    department_name VARCHAR2(100),

    -- DENORMALIZED: Project count updated by trigger (read-only in JPA)
    project_count NUMBER DEFAULT 0,

    CONSTRAINT fk_emp_dept FOREIGN KEY(dept_id) REFERENCES departments(dept_id)
);

/* FULL_TIME_EMPLOYEE (Subclass 1 - JOINED strategy) */
DROP TABLE full_time_employee CASCADE CONSTRAINTS;
CREATE TABLE full_time_employee (
    emp_id NUMBER PRIMARY KEY,
    annual_salary NUMBER(10,2),
    vacation_days NUMBER,
    benefits VARCHAR2(255),
    CONSTRAINT fk_ft_emp FOREIGN KEY(emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE
);

/* CONTRACT_EMPLOYEE (Subclass 2 - JOINED strategy) */
DROP TABLE contract_employee CASCADE CONSTRAINTS;
CREATE TABLE contract_employee (
    emp_id NUMBER PRIMARY KEY,
    hourly_rate NUMBER(8,2),
    contract_start DATE,
    contract_end DATE,
    agency_name VARCHAR2(100),
    CONSTRAINT fk_ct_emp FOREIGN KEY(emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE
);

/* PROJECTS TABLE */
DROP TABLE projects CASCADE CONSTRAINTS;
CREATE TABLE projects (
    project_id NUMBER PRIMARY KEY,
    project_name VARCHAR2(100) NOT NULL,
    description VARCHAR2(500),
    start_date DATE,
    budget NUMBER(12,2),
    status VARCHAR2(20) CHECK (status IN ('ACTIVE','COMPLETED','ON_HOLD')),

    -- DENORMALIZED: Employee count on project (read-only in JPA)
    employee_count NUMBER DEFAULT 0
);

/* EMPLOYEE_PROJECTS (Junction Table for M:N) */
DROP TABLE employee_projects CASCADE CONSTRAINTS;
CREATE TABLE employee_projects (
    emp_id NUMBER,
    project_id NUMBER,
    assignment_date DATE DEFAULT SYSDATE,
    role VARCHAR2(50),
    hours_allocated NUMBER,
    is_lead CHAR(1) DEFAULT 'N' CHECK (is_lead IN ('Y','N')),
    PRIMARY KEY(emp_id, project_id),
    CONSTRAINT fk_ep_emp FOREIGN KEY(emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE,
    CONSTRAINT fk_ep_proj FOREIGN KEY(project_id) REFERENCES projects(project_id) ON DELETE CASCADE
);

/* -------------------- TRIGGERS FOR DENORMALIZATION -------------------- */

/* TRIGGER 1: Cache department name in employee record on INSERT/UPDATE */
CREATE OR REPLACE TRIGGER trg_cache_dept_name
BEFORE INSERT OR UPDATE OF dept_id ON employees
FOR EACH ROW
DECLARE
    v_dept_name departments.dept_name%TYPE;
BEGIN
    SELECT dept_name INTO v_dept_name
    FROM departments
    WHERE dept_id = :NEW.dept_id;
    :NEW.department_name := v_dept_name;
EXCEPTION
    WHEN NO_DATA_FOUND THEN
        :NEW.department_name := NULL;
END;

/* TRIGGER 2: Update cached department_name in employees when dept_name changes */
CREATE OR REPLACE TRIGGER trg_update_dept_name_cache
AFTER UPDATE OF dept_name ON departments
FOR EACH ROW
BEGIN
    UPDATE employees
    SET department_name = :NEW.dept_name
    WHERE dept_id = :OLD.dept_id;
END;

/* TRIGGER 3: Update department employee_count when employee inserted */
CREATE OR REPLACE TRIGGER trg_dept_emp_count_insert
AFTER INSERT ON employees
FOR EACH ROW
BEGIN
    UPDATE departments
    SET employee_count = employee_count + 1
    WHERE dept_id = :NEW.dept_id;
END;

/* TRIGGER 4: Update department employee_count when employee deleted */
CREATE OR REPLACE TRIGGER trg_dept_emp_count_delete
AFTER DELETE ON employees
FOR EACH ROW
BEGIN
    UPDATE departments
    SET employee_count = employee_count - 1
    WHERE dept_id = :OLD.dept_id;
END;

/* TRIGGER 5: Update employee_count when department changed */
CREATE OR REPLACE TRIGGER trg_dept_emp_count_update
AFTER UPDATE OF dept_id ON employees
FOR EACH ROW
WHEN (OLD.dept_id <> NEW.dept_id)
BEGIN
    UPDATE departments
    SET employee_count = employee_count - 1
    WHERE dept_id = :OLD.dept_id;
    UPDATE departments
    SET employee_count = employee_count + 1
    WHERE dept_id = :NEW.dept_id;
END;

/* TRIGGER 6: Update employee project_count when assigned to project */
CREATE OR REPLACE TRIGGER trg_emp_proj_count_insert
AFTER INSERT ON employee_projects
FOR EACH ROW
BEGIN
    UPDATE employees
    SET project_count = project_count + 1
    WHERE emp_id = :NEW.emp_id;
    UPDATE projects
    SET employee_count = employee_count + 1
    WHERE project_id = :NEW.project_id;
END;

/* TRIGGER 7: Update counts when employee removed from project */
CREATE OR REPLACE TRIGGER trg_proj_count_delete
AFTER DELETE ON employee_projects
FOR EACH ROW
BEGIN
    UPDATE employees
    SET project_count = project_count - 1
    WHERE emp_id = :OLD.emp_id;
    UPDATE projects
    SET employee_count = employee_count - 1
    WHERE project_id = :OLD.project_id;
END;

/* -------------------- END OF SCHEMA -------------------- */
