/* =============================================================
   Flyway Migration V4: Seed Default Roles
   Insert USER, MANAGER, HR, and ADMIN roles
   ============================================================= */

-- Insert default roles
INSERT INTO roles (role_id, name, created_date, created_by)
VALUES (role_seq.NEXTVAL, 'USER', CURRENT_TIMESTAMP, 'SYSTEM');

INSERT INTO roles (role_id, name, created_date, created_by)
VALUES (role_seq.NEXTVAL, 'MANAGER', CURRENT_TIMESTAMP, 'SYSTEM');

INSERT INTO roles (role_id, name, created_date, created_by)
VALUES (role_seq.NEXTVAL, 'HR', CURRENT_TIMESTAMP, 'SYSTEM');

INSERT INTO roles (role_id, name, created_date, created_by)
VALUES (role_seq.NEXTVAL, 'ADMIN', CURRENT_TIMESTAMP, 'SYSTEM');

-- Create default admin user
-- Password is BCrypt hash of 'admin123'
INSERT INTO users (
    user_id,
    first_name,
    last_name,
    email,
    password,
    account_locked,
    enabled,
    created_date,
    created_by
) VALUES (
    user_seq.NEXTVAL,
    'System',
    'Administrator',
    'arhamad@qou.edu',
    '$2a$10$yZtKMSvsYSZvohPJXrPP.ekU96ZTRGtDt8mWHeN7Zh9e5MolJwxzm',
    'N',
    'Y',
    CURRENT_TIMESTAMP,
    'SYSTEM'
);

-- Assign ADMIN role to default admin user
INSERT INTO user_roles (user_id, roles_id)
SELECT u.user_id, r.role_id
FROM users u, roles r
WHERE u.email = 'arhamad@qou.edu' AND r.name = 'ADMIN';

COMMIT;
