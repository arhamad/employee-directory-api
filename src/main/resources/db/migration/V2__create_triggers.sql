/* =============================================================
   Flyway Migration V2: Create Triggers for Denormalization
   These triggers maintain denormalized columns automatically
   ============================================================= */

-- Trigger 1: Cache department name in employee record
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
END;
/

-- Trigger 2: Update cached department_name when dept_name changes
CREATE OR REPLACE TRIGGER trg_update_dept_name_cache
AFTER UPDATE OF dept_name ON departments
FOR EACH ROW
BEGIN
    UPDATE employees
    SET department_name = :NEW.dept_name
    WHERE dept_id = :OLD.dept_id;
END;
/

-- Trigger 3: Update department employee_count on INSERT
CREATE OR REPLACE TRIGGER trg_dept_emp_count_insert
AFTER INSERT ON employees
FOR EACH ROW
BEGIN
    UPDATE departments
    SET employee_count = employee_count + 1
    WHERE dept_id = :NEW.dept_id;
END;
/

-- Trigger 4: Update department employee_count on DELETE
CREATE OR REPLACE TRIGGER trg_dept_emp_count_delete
AFTER DELETE ON employees
FOR EACH ROW
BEGIN
    UPDATE departments
    SET employee_count = employee_count - 1
    WHERE dept_id = :OLD.dept_id;
END;
/

-- Trigger 5: Update employee_count when department changed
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
/

-- Trigger 6: Update project_count when employee assigned to project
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
/

-- Trigger 7: Update counts when employee removed from project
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
/

-- Trigger 8: Update counts when employee-project assignment is updated
CREATE OR REPLACE TRIGGER trg_emp_proj_count_update
AFTER UPDATE ON employee_projects
FOR EACH ROW
WHEN (OLD.emp_id <> NEW.emp_id OR OLD.project_id <> NEW.project_id)
BEGIN
    -- Decrement counts for old assignment
    UPDATE employees
    SET project_count = project_count - 1
    WHERE emp_id = :OLD.emp_id;

    UPDATE projects
    SET employee_count = employee_count - 1
    WHERE project_id = :OLD.project_id;

    -- Increment counts for new assignment
    UPDATE employees
    SET project_count = project_count + 1
    WHERE emp_id = :NEW.emp_id;

    UPDATE projects
    SET employee_count = employee_count + 1
    WHERE project_id = :NEW.project_id;
END;
/
