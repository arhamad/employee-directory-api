/* =============================================================
   Flyway Migration V3: Create Authentication Tables
   Users, Roles, and User-Roles junction table
   ============================================================= */

-- Create sequences for users and roles
CREATE SEQUENCE user_seq START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE role_seq START WITH 1 INCREMENT BY 1;

-- Users table
CREATE TABLE users (
    user_id NUMBER PRIMARY KEY,
    first_name VARCHAR2(50) NOT NULL,
    last_name VARCHAR2(50) NOT NULL,
    email VARCHAR2(100) UNIQUE NOT NULL,
    password VARCHAR2(255) NOT NULL,
    account_locked CHAR(1) DEFAULT 'N' CHECK (account_locked IN ('Y','N')),
    enabled CHAR(1) DEFAULT 'Y' CHECK (enabled IN ('Y','N')),
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- Roles table
CREATE TABLE roles (
    role_id NUMBER PRIMARY KEY,
    name VARCHAR2(50) UNIQUE NOT NULL,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    last_modified_date TIMESTAMP,
    created_by VARCHAR2(50) NOT NULL,
    last_modified_by VARCHAR2(50)
);

-- User-Roles junction table (Many-to-Many)
CREATE TABLE user_roles (
    user_id NUMBER NOT NULL,
    roles_id NUMBER NOT NULL,
    PRIMARY KEY (user_id, roles_id),
    CONSTRAINT fk_ur_user FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE,
    CONSTRAINT fk_ur_role FOREIGN KEY (roles_id) REFERENCES roles(role_id) ON DELETE CASCADE
);

-- Create indexes for performance
-- Note: email and name columns already have unique indexes from UNIQUE constraints
-- Only create indexes for foreign key columns
CREATE INDEX idx_user_roles_user ON user_roles(user_id);
CREATE INDEX idx_user_roles_role ON user_roles(roles_id);
