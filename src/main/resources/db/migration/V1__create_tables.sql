/* =============================================================
   Flyway Migration V1: Create Tables and Sequences
   Employee Directory API - Production Database Setup
   ============================================================= */

-- Create sequences
CREATE SEQUENCE seq_dept START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_emp START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_proj START WITH 1 INCREMENT BY 1;

-- Departments table
CREATE TABLE departments (
    dept_id NUMBER PRIMARY KEY,
    dept_name VARCHAR2(100) UNIQUE NOT NULL,
    location VARCHAR2(100),
    employee_count NUMBER DEFAULT 0,
    created_date DATE DEFAULT SYSDATE
);

-- Employees table (superclass for JOINED inheritance)
CREATE TABLE employees (
    emp_id NUMBER PRIMARY KEY,
    first_name VARCHAR2(50) NOT NULL,
    last_name VARCHAR2(50) NOT NULL,
    email VARCHAR2(100) UNIQUE NOT NULL,
    phone VARCHAR2(20),
    hire_date DATE NOT NULL,
    dept_id NUMBER NOT NULL,
    employee_type VARCHAR2(2) CHECK (employee_type IN ('FT','CT')),
    department_name VARCHAR2(100),
    project_count NUMBER DEFAULT 0,
    CONSTRAINT fk_emp_dept FOREIGN KEY(dept_id) REFERENCES departments(dept_id)
);

-- Full-time employees (subclass)
CREATE TABLE full_time_employee (
    emp_id NUMBER PRIMARY KEY,
    annual_salary NUMBER(10,2),
    vacation_days NUMBER,
    benefits VARCHAR2(255),
    CONSTRAINT fk_ft_emp FOREIGN KEY(emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE
);

-- Contract employees (subclass)
CREATE TABLE contract_employee (
    emp_id NUMBER PRIMARY KEY,
    hourly_rate NUMBER(8,2),
    contract_start DATE,
    contract_end DATE,
    agency_name VARCHAR2(100),
    CONSTRAINT fk_ct_emp FOREIGN KEY(emp_id) REFERENCES employees(emp_id) ON DELETE CASCADE
);

-- Projects table
CREATE TABLE projects (
    project_id NUMBER PRIMARY KEY,
    project_name VARCHAR2(100) NOT NULL,
    description VARCHAR2(500),
    start_date DATE,
    budget NUMBER(12,2),
    status VARCHAR2(20) CHECK (status IN ('ACTIVE','COMPLETED','ON_HOLD')),
    employee_count NUMBER DEFAULT 0
);

-- Employee-Project junction table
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
