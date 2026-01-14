# Employee Directory REST API

A comprehensive Spring Boot REST API for managing employee directory with JWT authentication, role-based authorization, departments, projects, and employee-project assignments.

## Features

- **JWT Authentication & Authorization** with Spring Security
- **Role-Based Access Control** (ADMIN, HR, MANAGER, EMPLOYEE)
- **User & Role Management** with secure endpoints
- **Full CRUD Operations** for Departments, Employees, Projects, and Employee-Project Assignments
- **JPA JOINED Inheritance** for employee types (Full-time & Contract employees)
- **Oracle Database** with triggers for denormalized columns
- **MapStruct** for entity ↔ DTO mapping with @Named methods
- **Comprehensive Validation** with Bean Validation
- **Global Exception Handling** with standardized error responses
- **Flyway Migrations** for database version control
- **API Versioning** with /v1 prefix
- **RESTful API Design** following best practices
- **Unit & Integration Tests** for training purposes

## Tech Stack

- **Spring Boot** 4.0.0
- **Java** 17
- **Spring Security** with JWT
- **Spring Data JPA** (Hibernate)
- **Oracle Database** XE
- **Flyway** (Database migrations)
- **MapStruct** 1.5.5 (DTO mapping)
- **Lombok** (Boilerplate reduction)
- **Bean Validation** (jakarta.validation)
- **JJWT** 0.11.5 (JSON Web Tokens)

## Project Structure

```
src/main/java/edu/qou/employee/directory/api/
├── auth/                       # Authentication & Authorization Module
│   ├── config/
│   │   ├── ApplicationConfig.java
│   │   └── SecurityConfiguration.java
│   ├── controller/
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   └── RoleController.java
│   ├── filter/
│   │   └── JwtFilter.java
│   ├── model/
│   │   ├── dto/              # Auth DTOs
│   │   ├── entity/           # User, Role entities
│   │   └── mapper/           # UserMapper, RoleMapper
│   ├── repository/
│   │   ├── UserRepository.java
│   │   └── RoleRepository.java
│   └── service/
│       ├── AuthService.java
│       ├── JwtService.java
│       ├── UserService.java
│       ├── RoleService.java
│       ├── UserSecurityService.java
│       └── impl/
├── common/                     # Shared Components
│   ├── exception/
│   │   ├── GlobalExceptionHandler.java
│   │   ├── ResourceNotFoundException.java
│   │   └── DuplicateResourceException.java
│   └── model/
│       └── BaseEntity.java
├── department/                 # Department Module
│   ├── controller/
│   ├── model/
│   ├── repository/
│   └── service/
├── employee/                   # Employee Module
│   ├── controller/
│   ├── model/
│   │   ├── entity/           # Employee, FullTimeEmployee, ContractEmployee
│   │   ├── dto/
│   │   └── mapper/
│   ├── repository/
│   └── service/
└── project/                    # Project Module
    ├── controller/
    ├── model/
    ├── repository/
    └── service/
```

## Prerequisites

- **JDK 17** or higher
- **Maven 3.8+**
- **Oracle Database 11g+** (or Oracle XE for development)

## Authentication & Security

This API uses **JWT (JSON Web Token)** for authentication and **Role-Based Access Control** for authorization.

### User Roles

- **ADMIN**: Full system access, can manage users, roles, and all resources
- **HR**: Can manage users and departments
- **MANAGER**: Can manage their assigned department and employees
- **EMPLOYEE**: Basic access, can view their own profile

### Getting Started with Authentication

1. **Register a new user** (creates EMPLOYEE role by default):
```bash
POST /api/v1/auth/register
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john@example.com",
  "password": "password123"
}
```

2. **Login** to get JWT token:
```bash
POST /api/v1/auth/login
{
  "email": "john@example.com",
  "password": "password123"
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "john@example.com",
  "roles": ["EMPLOYEE"],
  "message": "Login successful"
}
```

3. **Use the token** in subsequent requests:
```bash
Authorization: Bearer <your-jwt-token>
```

### JWT Configuration

JWT settings are configured in `application-dev.yml`:
- **Token expiration**: 10 minutes (600000 ms)
- **Secret key**: Base64 encoded secret (change in production!)

### Default Roles

The system seeds these default roles via Flyway migration (`V4__seed_default_roles.sql`):
- ADMIN
- HR
- MANAGER
- EMPLOYEE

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

Base URL: `http://localhost:8080/api`

**Note**: Most endpoints require authentication. Include the JWT token in the `Authorization` header:
```
Authorization: Bearer <your-jwt-token>
```

### Authentication

| Method | Endpoint | Description | Auth Required | Status Codes |
|--------|----------|-------------|---------------|--------------|
| POST | `/v1/auth/register` | Register new user | No | 200, 400, 409 |
| POST | `/v1/auth/login` | Login and get JWT token | No | 200, 401 |

### Users

| Method | Endpoint | Description | Auth Required | Roles | Status Codes |
|--------|----------|-------------|---------------|-------|--------------|
| GET | `/v1/users/me` | Get current user profile | Yes | Any | 200, 401 |
| PUT | `/v1/users/me` | Update current user profile | Yes | Any | 200, 400, 401 |
| GET | `/v1/users` | List all users | Yes | HR, ADMIN | 200, 403 |
| GET | `/v1/users/{userId}` | Get user by ID | Yes | HR, ADMIN, or own profile | 200, 403, 404 |
| POST | `/v1/users` | Create new user | Yes | HR, ADMIN | 201, 400, 403, 409 |
| PUT | `/v1/users/{userId}` | Update user | Yes | HR, ADMIN | 200, 400, 403, 404 |
| DELETE | `/v1/users/{userId}` | Delete user | Yes | ADMIN | 204, 403, 404 |
| POST | `/v1/users/{userId}/roles` | Assign roles to user | Yes | ADMIN | 200, 400, 403, 404 |

### Roles

| Method | Endpoint | Description | Auth Required | Roles | Status Codes |
|--------|----------|-------------|---------------|-------|--------------|
| GET | `/v1/roles` | List all roles | Yes | HR, ADMIN | 200, 403 |
| GET | `/v1/roles/{roleId}` | Get role by ID | Yes | HR, ADMIN | 200, 403, 404 |
| POST | `/v1/roles` | Create new role | Yes | ADMIN | 201, 400, 403 |
| PUT | `/v1/roles/{roleId}` | Update role | Yes | ADMIN | 200, 400, 403, 404 |
| DELETE | `/v1/roles/{roleId}` | Delete role | Yes | ADMIN | 204, 403, 404 |

### Departments

| Method | Endpoint | Description | Auth Required | Roles | Status Codes |
|--------|----------|-------------|---------------|-------|--------------|
| POST | `/v1/departments` | Create department | Yes | ADMIN | 201, 403, 409 |
| GET | `/v1/departments` | List all departments | Yes | Any | 200 |
| GET | `/v1/departments/{id}` | Get department by ID | Yes | MANAGER, HR, ADMIN, or dept member | 200, 403, 404 |
| GET | `/v1/departments/search?name=xyz` | Search by name | Yes | Any | 200, 404 |
| PUT | `/v1/departments/{id}` | Update department | Yes | HR, ADMIN, or dept manager | 200, 403, 404, 409 |
| DELETE | `/v1/departments/{id}` | Delete department | Yes | ADMIN | 204, 403, 404 |

### Employees

| Method | Endpoint | Description | Auth Required | Roles | Status Codes |
|--------|----------|-------------|---------------|-------|--------------|
| POST | `/v1/employees/full-time` | Create full-time employee | Yes | HR, ADMIN | 201, 403, 409 |
| POST | `/v1/employees/contract` | Create contract employee | Yes | HR, ADMIN | 201, 403, 409 |
| GET | `/v1/employees` | List all employees | Yes | Any | 200 |
| GET | `/v1/employees?deptId=1` | Filter by department | Yes | Any | 200 |
| GET | `/v1/employees?type=FULL_TIME` | Filter by type | Yes | Any | 200 |
| GET | `/v1/employees/{id}` | Get employee by ID | Yes | Any | 200, 404 |
| PUT | `/v1/employees/full-time/{id}` | Update full-time employee | Yes | HR, ADMIN, or own profile | 200, 403, 404, 409 |
| PUT | `/v1/employees/contract/{id}` | Update contract employee | Yes | HR, ADMIN, or own profile | 200, 403, 404, 409 |
| DELETE | `/v1/employees/{id}` | Delete employee | Yes | HR, ADMIN | 204, 403, 404 |

### Projects

| Method | Endpoint | Description | Auth Required | Roles | Status Codes |
|--------|----------|-------------|---------------|-------|--------------|
| POST | `/v1/projects` | Create project | Yes | MANAGER, HR, ADMIN | 201, 403 |
| GET | `/v1/projects` | List all projects | Yes | Any | 200 |
| GET | `/v1/projects?status=ACTIVE` | Filter by status | Yes | Any | 200 |
| GET | `/v1/projects/{id}` | Get project by ID | Yes | Any | 200, 404 |
| PUT | `/v1/projects/{id}` | Update project | Yes | MANAGER, HR, ADMIN | 200, 403, 404 |
| DELETE | `/v1/projects/{id}` | Delete project | Yes | ADMIN | 204, 403, 404 |

### Employee-Project Assignments

| Method | Endpoint | Description | Auth Required | Roles | Status Codes |
|--------|----------|-------------|---------------|-------|--------------|
| POST | `/v1/employee-projects` | Assign employee to project | Yes | MANAGER, HR, ADMIN | 201, 403, 404, 409 |
| PUT | `/v1/employee-projects` | Update assignment | Yes | MANAGER, HR, ADMIN | 200, 403, 404 |
| DELETE | `/v1/employee-projects?empId=1&projectId=1` | Remove assignment | Yes | MANAGER, HR, ADMIN | 204, 403, 404 |
| GET | `/v1/employee-projects/employee/{empId}` | Get employee's projects | Yes | Any | 200 |
| GET | `/v1/employee-projects/project/{projectId}` | Get project's employees | Yes | Any | 200 |

## Example Requests

### Authentication Examples

#### Register New User

```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123"
  }'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "john@example.com",
  "roles": ["EMPLOYEE"],
  "message": "Registration successful"
}
```

#### Login

```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "john@example.com",
  "roles": ["EMPLOYEE"],
  "message": "Login successful"
}
```

#### Get Current User Profile

```bash
curl -X GET http://localhost:8080/api/v1/users/me \
  -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
```

### Department Examples

#### Create Department (Requires ADMIN role)

```bash
curl -X POST http://localhost:8080/api/v1/departments \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-jwt-token>" \
  -d '{
    "deptName": "Engineering",
    "location": "Building A"
  }'
```

**Note**: Replace `<your-jwt-token>` with the actual token from login response.

### Employee Examples

#### Create Full-Time Employee (Requires HR or ADMIN role)

```bash
curl -X POST http://localhost:8080/api/v1/employees/full-time \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-jwt-token>" \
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

#### Create Contract Employee (Requires HR or ADMIN role)

```bash
curl -X POST http://localhost:8080/api/v1/employees/contract \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-jwt-token>" \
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

### Project Examples

#### Create Project (Requires MANAGER, HR, or ADMIN role)

```bash
curl -X POST http://localhost:8080/api/v1/projects \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-jwt-token>" \
  -d '{
    "projectName": "Cloud Migration",
    "description": "Migrate infrastructure to AWS",
    "startDate": "2023-01-01",
    "budget": 500000.00,
    "status": "ACTIVE"
  }'
```

#### Assign Employee to Project (Requires MANAGER, HR, or ADMIN role)

```bash
curl -X POST http://localhost:8080/api/v1/employee-projects \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <your-jwt-token>" \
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
- **401 Unauthorized**: Missing or invalid JWT token
- **403 Forbidden**: Insufficient permissions (user lacks required role)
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
