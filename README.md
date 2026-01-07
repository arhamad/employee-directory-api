# Employee Directory REST API

A comprehensive Spring Boot REST API for managing employee directory with departments, projects, and employee-project assignments.

## Features

- **Full CRUD Operations** for Departments, Employees, Projects, and Employee-Project Assignments
- **JPA JOINED Inheritance** for employee types (Full-time & Contract employees)
- **Oracle Database** with triggers for denormalized columns
- **Java Records** for immutable DTOs (request/response)
- **Composite Keys** using @EmbeddedId with @MapsId
- **Hibernate YesNoConverter** for Boolean ↔ CHAR(1) 'Y'/'N' mapping
- **MapStruct** for entity ↔ DTO mapping with global configuration
- **Comprehensive Validation** with Bean Validation
- **Global Exception Handling** with standardized error responses
- **Dual-Profile Setup**: Dev (SQL scripts) and Prod (Flyway migrations)
- **API Versioning** with /v1 prefix
- **RESTful API Design** following best practices

## Tech Stack

- **Spring Boot** 4.0.0
- **Java** 17
- **Spring Data JPA** (Hibernate)
- **Oracle Database** XE
- **Flyway** (Production migrations)
- **MapStruct** 1.5.5 (DTO mapping)
- **Lombok** (Boilerplate reduction)
- **Bean Validation** (jakarta.validation)

## Project Structure

```
src/main/java/edu/qou/employee/directory/api/
├── config/                   # Configuration classes
│   └── MapStructConfig.java
├── controller/               # REST Controllers
│   ├── DepartmentController.java
│   ├── EmployeeController.java
│   ├── ProjectController.java
│   └── EmployeeProjectController.java
├── dto/                      # Data Transfer Objects
│   ├── request/
│   │   ├── DepartmentRequest.java
│   │   ├── FullTimeEmployeeRequest.java
│   │   ├── ContractEmployeeRequest.java
│   │   ├── ProjectRequest.java
│   │   └── EmployeeProjectAssignmentRequest.java
│   └── response/
│       ├── DepartmentResponse.java
│       ├── EmployeeResponse.java (abstract)
│       ├── FullTimeEmployeeResponse.java
│       ├── ContractEmployeeResponse.java
│       ├── ProjectResponse.java
│       └── EmployeeProjectResponse.java
├── exception/                # Custom Exceptions
│   ├── ResourceNotFoundException.java
│   ├── DuplicateResourceException.java
│   ├── BusinessValidationException.java
│   ├── InvalidOperationException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java
├── mapper/                   # MapStruct Mappers
│   ├── DepartmentMapper.java
│   ├── FullTimeEmployeeMapper.java
│   ├── ContractEmployeeMapper.java
│   ├── ProjectMapper.java
│   └── EmployeeProjectMapper.java
├── model/                    # Domain Models
│   ├── entity/
│   │   ├── Department.java
│   │   ├── Employee.java (abstract)
│   │   ├── FullTimeEmployee.java
│   │   ├── ContractEmployee.java
│   │   ├── Project.java
│   │   └── EmployeeProject.java
│   ├── enums/
│   │   ├── EmployeeType.java
│   │   ├── ProjectStatus.java
│   │   └── YesNo.java
│   └── composite/
│       └── EmployeeProjectId.java
├── repository/               # Data Access Layer
│   ├── DepartmentRepository.java
│   ├── EmployeeRepository.java
│   ├── FullTimeEmployeeRepository.java
│   ├── ContractEmployeeRepository.java
│   ├── ProjectRepository.java
│   └── EmployeeProjectRepository.java
└── service/                  # Business Logic Layer
    ├── DepartmentService.java
    ├── EmployeeService.java
    ├── ProjectService.java
    ├── EmployeeProjectService.java
    └── impl/
        ├── DepartmentServiceImpl.java
        ├── EmployeeServiceImpl.java
        ├── ProjectServiceImpl.java
        └── EmployeeProjectServiceImpl.java
```

## Prerequisites

- **JDK 17** or higher
- **Maven 3.8+**
- **Oracle Database 11g+** (or Oracle XE for development)

## Database Setup

### Development Environment

1. Create Oracle database user:

```sql
-- Connect as SYSTEM or DBA
CREATE USER employee_dev IDENTIFIED BY dev_password;
GRANT CONNECT, RESOURCE TO employee_dev;
GRANT UNLIMITED TABLESPACE TO employee_dev;
```

2. Update `src/main/resources/application-dev.yml` with your database connection details.

### Production Environment

1. Create Oracle database user:

```sql
CREATE USER employee_prod IDENTIFIED BY your_secure_password;
GRANT CONNECT, RESOURCE TO employee_prod;
GRANT UNLIMITED TABLESPACE TO employee_prod;
```

2. Set environment variables for database credentials:

```bash
export DB_USERNAME=employee_prod
export DB_PASSWORD=your_secure_password
```

## Running the Application

### Development Profile (with SQL scripts)

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

This will:
- Initialize the database using `schema.sql` (tables, sequences, triggers)
- Load sample data from `data.sql`
- Start the application on port 8080

### Production Profile (with Flyway)

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=prod
```

This will:
- Run Flyway migrations from `src/main/resources/db/migration/`
- Start the application on port 8080

### Build the Application

```bash
# Clean and build
./mvnw clean package

# Run the JAR
java -jar target/employee-directory-api-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

## API Endpoints

Base URL: `http://localhost:8080`

### Departments

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| POST | `/api/v1/departments` | Create department | 201, 409 |
| GET | `/api/v1/departments` | List all departments | 200 |
| GET | `/api/v1/departments/{id}` | Get department by ID | 200, 404 |
| GET | `/api/v1/departments/search?name=xyz` | Search by name | 200, 404 |
| PUT | `/api/v1/departments/{id}` | Update department | 200, 404, 409 |
| DELETE | `/api/v1/departments/{id}` | Delete department | 204, 404 |

### Employees

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| POST | `/api/v1/employees/full-time` | Create full-time employee | 201, 409 |
| POST | `/api/v1/employees/contract` | Create contract employee | 201, 409 |
| GET | `/api/v1/employees` | List all employees | 200 |
| GET | `/api/v1/employees?deptId=1` | Filter by department | 200 |
| GET | `/api/v1/employees?type=FULL_TIME` | Filter by type | 200 |
| GET | `/api/v1/employees/{id}` | Get employee by ID | 200, 404 |
| PUT | `/api/v1/employees/full-time/{id}` | Update full-time employee | 200, 404, 409 |
| PUT | `/api/v1/employees/contract/{id}` | Update contract employee | 200, 404, 409 |
| DELETE | `/api/v1/employees/{id}` | Delete employee | 204, 404 |

### Projects

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| POST | `/api/v1/projects` | Create project | 201 |
| GET | `/api/v1/projects` | List all projects | 200 |
| GET | `/api/v1/projects?status=ACTIVE` | Filter by status | 200 |
| GET | `/api/v1/projects/{id}` | Get project by ID | 200, 404 |
| PUT | `/api/v1/projects/{id}` | Update project | 200, 404 |
| DELETE | `/api/v1/projects/{id}` | Delete project | 204, 404 |

### Employee-Project Assignments

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| POST | `/api/v1/employee-projects` | Assign employee to project | 201, 404, 409 |
| PUT | `/api/v1/employee-projects` | Update assignment | 200, 404 |
| DELETE | `/api/v1/employee-projects?empId=1&projectId=1` | Remove assignment | 204, 404 |
| GET | `/api/v1/employee-projects/employee/{empId}` | Get employee's projects | 200 |
| GET | `/api/v1/employee-projects/project/{projectId}` | Get project's employees | 200 |

## Example Requests

### Create Department

```bash
curl -X POST http://localhost:8080/api/v1/departments \
  -H "Content-Type: application/json" \
  -d '{
    "deptName": "Engineering",
    "location": "Building A"
  }'
```

### Create Full-Time Employee

```bash
curl -X POST http://localhost:8080/api/v1/employees/full-time \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phone": "555-1234",
    "hireDate": "2023-01-15",
    "deptId": 1,
    "annualSalary": 75000.00,
    "vacationDays": 20,
    "benefits": "Health, Dental, 401k"
  }'
```

### Create Contract Employee

```bash
curl -X POST http://localhost:8080/api/v1/employees/contract \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Jane",
    "lastName": "Smith",
    "email": "jane.smith@example.com",
    "phone": "555-5678",
    "hireDate": "2023-06-01",
    "deptId": 1,
    "hourlyRate": 45.00,
    "contractStart": "2023-06-01",
    "contractEnd": "2024-06-01",
    "agencyName": "TechStaff Inc"
  }'
```

### Create Project

```bash
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -d '{
    "projectName": "Cloud Migration",
    "description": "Migrate infrastructure to AWS",
    "startDate": "2023-01-01",
    "budget": 500000.00,
    "status": "ACTIVE"
  }'
```

### Assign Employee to Project

```bash
curl -X POST http://localhost:8080/api/v1/employee-projects \
  -H "Content-Type: application/json" \
  -d '{
    "empId": 1,
    "projectId": 1,
    "assignmentDate": "2023-01-05",
    "role": "Lead Developer",
    "hoursAllocated": 160,
    "isLead": true
  }'
```

## Error Responses

All errors return a standardized JSON response:

```json
{
  "timestamp": "2023-12-14T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Employee not found with ID: 999",
  "path": "/api/v1/employees/999"
}
```

### HTTP Status Codes

- **200 OK**: Successful GET/PUT request
- **201 Created**: Successful POST request
- **204 No Content**: Successful DELETE request
- **400 Bad Request**: Validation errors or business rule violations
- **404 Not Found**: Resource not found
- **409 Conflict**: Duplicate resource (e.g., email already exists)
- **500 Internal Server Error**: Unexpected server error

### Validation Errors

Validation errors include field-level details:

```json
{
  "timestamp": "2023-12-14T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Request validation failed",
  "path": "/api/v1/employees/full-time",
  "validationErrors": {
    "email": "Invalid email format",
    "annualSalary": "Annual salary must be positive"
  }
}
```

## Database Schema

The database consists of 6 tables with JOINED inheritance:

- **departments**: Organizational departments
- **employees**: Employee superclass (with employee_type discriminator)
- **full_time_employee**: Full-time employee details
- **contract_employee**: Contract employee details
- **projects**: Company projects
- **employee_projects**: M:N junction table for employee-project assignments

### Key Features:

- **3 Sequences**: seq_dept, seq_emp, seq_proj
- **7 Triggers**: Maintain denormalized columns (employee_count, department_name, project_count)
- **JOINED Inheritance**: employees → full_time_employee + contract_employee
- **Denormalized Fields**: Read-only in JPA (`insertable=false, updatable=false`), maintained by database triggers
- **Composite Primary Key**: EmployeeProjectId with @EmbeddedId and @MapsId pattern
- **YesNoConverter**: Hibernate's built-in converter for Boolean ↔ 'Y'/'N' database mapping

## Testing

### Using cURL

See "Example Requests" section above.

### Using Postman

Import the Postman collection from `postman_collection.json` (included in project root).

### Manual Testing Steps

1. **Create a department**
   - Verify `employee_count` is 0

2. **Create full-time employee**
   - Verify `department_name` is cached
   - Verify department's `employee_count` incremented

3. **Create project**
   - Verify `employee_count` is 0

4. **Assign employee to project**
   - Verify employee's `project_count` incremented
   - Verify project's `employee_count` incremented

5. **Update employee's department**
   - Verify triggers update counts in both old and new departments

6. **Delete employee**
   - Verify cascade deletion to employee_projects
   - Verify department and project counts decremented

## Troubleshooting

### Database Connection Issues

- Ensure Oracle database is running
- Check connection details in `application-dev.yml` or `application-prod.yml`
- Verify user has necessary grants

### Compilation Errors

```bash
# Clean and rebuild to regenerate MapStruct implementations
./mvnw clean compile
```

### MapStruct Not Generating Implementations

- Ensure annotation processor paths are correctly configured in pom.xml
- Verify Lombok processes before MapStruct

### Flyway Migration Errors

- Check migration file versions (V1__, V2__, etc.)
- Ensure migrations are idempotent
- Manually rollback if needed and rerun

## License

This is a training project for educational purposes.

## Contact

For questions or issues, please contact the development team.
