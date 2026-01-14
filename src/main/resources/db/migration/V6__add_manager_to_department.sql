/* =============================================================
   Flyway Migration V6: Add Manager to Department
   Add manager_id column to departments table
   ============================================================= */

-- Add manager_id column to departments table
ALTER TABLE departments
ADD manager_id NUMBER;

-- Add foreign key constraint to users table
ALTER TABLE departments
ADD CONSTRAINT fk_dept_manager
FOREIGN KEY (manager_id) REFERENCES users(user_id)
ON DELETE SET NULL;

-- Add comment
COMMENT ON COLUMN departments.manager_id IS 'User ID of the department manager';
