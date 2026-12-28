# Employee Management System – Microservices Architecture

A backend project developed using **Spring Boot and Spring Cloud Microservices** to manage employee and department information. The application follows a microservices architecture in which Employee and Department services operate independently and communicate with each other.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Spring Cloud
- Netflix Eureka Server
- Spring Cloud API Gateway (WebFlux)
- RestTemplate
- Maven
- Postman
- Git and GitHub

## Project Architecture

The project currently consists of four main applications:

| Service | Port | Description |
|---|---:|---|
| Employee Microservice | 8081 | Manages employee information |
| Department Microservice | 8082 | Manages department information |
| Eureka Server | 8761 | Service discovery and registration |
| API Gateway | 8080 | Central entry point for API requests |

## Project Structure

```text
Springboot-Micro-Service/
│
├── EmployeeMicroService/
│
├── DepartmentMicroService/
│
├── EurekaServer/
│
└── APIGateway/
```

## Implemented Features

### 1. Employee Microservice

Developed Employee Microservice to perform employee management operations.

**Features:**

- Add a new employee.
- Retrieve all employees.
- Retrieve an employee using employee ID.
- Update employee details.
- Delete an employee.
- Search employee using email.
- Search employee using name.
- Search employees using salary.
- Retrieve employee details along with department information.
- Retrieve all employees along with their respective department information.

**Database:** `employeedb`

**Base URL:** `http://localhost:8081/api`

#### Employee API Endpoints

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/employees` | Add employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/email/{email}` | Search employee by email |
| GET | `/api/employees/empname/{name}` | Search employee by name |
| GET | `/api/employees/empsalary/{salary}` | Search employee by salary |
| GET | `/api/employees/dept/{id}` | Get employee with department details |
| GET | `/api/employees/dept` | Get all employees with department details |

#### Employee API Examples

```http
POST   http://localhost:8081/api/employees
GET    http://localhost:8081/api/employees
GET    http://localhost:8081/api/employees/1
PUT    http://localhost:8081/api/employees/1
DELETE http://localhost:8081/api/employees/1

GET    http://localhost:8081/api/employees/email/test@gmail.com
GET    http://localhost:8081/api/employees/empname/Rahul
GET    http://localhost:8081/api/employees/empsalary/50000
GET    http://localhost:8081/api/employees/dept/1
GET    http://localhost:8081/api/employees/dept
```

### 2. Department Microservice

Developed Department Microservice to manage department information independently.

**Features:**

- Add a new department.
- Retrieve all departments.
- Retrieve department using department ID.
- Update department details.
- Delete department.
- Search department by name.
- Search department by location.

**Database:** `departmentdb`

**Base URL:** `http://localhost:8082/api/departments`

#### Department API Endpoints

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/api/departments` | Add department |
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get department by ID |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |
| GET | `/api/departments/deptname/{name}` | Search department by name |
| GET | `/api/departments/deptloc/{location}` | Search department by location |

#### Department API Examples

```http
POST   http://localhost:8082/api/departments
GET    http://localhost:8082/api/departments
GET    http://localhost:8082/api/departments/1
PUT    http://localhost:8082/api/departments/1
DELETE http://localhost:8082/api/departments/1

GET    http://localhost:8082/api/departments/deptname/IT
GET    http://localhost:8082/api/departments/deptloc/Nashik
```

### 3. Service Discovery – Eureka Server

Implemented Netflix Eureka Server for service registration and discovery.

**Features:**

- Configured Eureka Server on port `8761`.
- Registered Employee Microservice with Eureka.
- Registered Department Microservice with Eureka.
- Registered API Gateway with Eureka.
- Monitor registered microservices through the Eureka dashboard.

**Eureka Dashboard:**

`http://localhost:8761/`

### 4. Inter-Service Communication – RestTemplate

Implemented communication between Employee and Department Microservices using RestTemplate.

**Features:**

- Fetch department information using department ID.
- Combine employee and department information.
- Retrieve all employees along with their respective department details.

The Employee Microservice communicates with the Department Microservice to retrieve department information.

### 5. API Gateway – Spring Cloud Gateway (WebFlux)

Implemented Spring Cloud API Gateway using the reactive WebFlux architecture.

The API Gateway acts as a single entry point for accessing multiple microservices.

**Gateway URL:** `http://localhost:8080`

#### Gateway Routing Configuration

| Service | Gateway Route | Destination |
|---|---|---|
| Employee Service | `/api/employees/**` | `http://localhost:8081` |
| Department Service | `/api/departments/**` | `http://localhost:8082` |

#### Employee APIs Through API Gateway

```http
POST   http://localhost:8080/api/employees
GET    http://localhost:8080/api/employees
GET    http://localhost:8080/api/employees/1
PUT    http://localhost:8080/api/employees/1
DELETE http://localhost:8080/api/employees/1

GET    http://localhost:8080/api/employees/email/test@gmail.com
GET    http://localhost:8080/api/employees/empname/Rahul
GET    http://localhost:8080/api/employees/empsalary/50000
GET    http://localhost:8080/api/employees/dept/1
GET    http://localhost:8080/api/employees/dept
```

#### Department APIs Through API Gateway

```http
POST   http://localhost:8080/api/departments
GET    http://localhost:8080/api/departments
GET    http://localhost:8080/api/departments/1
PUT    http://localhost:8080/api/departments/1
DELETE http://localhost:8080/api/departments/1

GET    http://localhost:8080/api/departments/deptname/IT
GET    http://localhost:8080/api/departments/deptloc/Nashik
```

The gateway currently uses direct service URLs for routing.

## Database Configuration

Two independent MySQL databases are used:

| Microservice | Database |
|---|---|
| Employee Microservice | `employeedb` |
| Department Microservice | `departmentdb` |

Each microservice manages its own database and data independently.

Employee and Department information is combined through inter-service REST communication rather than a cross-database JPA relationship.

## 6. Database Configuration and Schema – MySQL

The project uses two independent MySQL databases. Each microservice maintains its own database and tables.

| Microservice | Database | Table |
|---|---|---|
| Employee Microservice | `employeedb` | `employee` |
| Department Microservice | `departmentdb` | `department` |

### 6.1 Create Databases

```sql
CREATE DATABASE IF NOT EXISTS employeedb;

CREATE DATABASE IF NOT EXISTS departmentdb;
```

Verify database creation:

```sql
SHOW DATABASES;
```

### 6.2 Employee Database Schema

**Database:** `employeedb`

**Table:** `employee`

The Employee table stores employee information and the corresponding department ID.

#### Employee Table Structure

| Column Name | Data Type | Constraint | Description |
|---|---|---|---|
| employeeid | INT | Primary Key, Auto Increment | Unique employee ID |
| employee_Name | VARCHAR(255) | - | Employee name |
| email | VARCHAR(255) | - | Employee email |
| salary | DOUBLE | - | Employee salary |
| department_Id | INT | - | Reference ID of department |

#### SQL Queries

Select Employee Database:

```sql
USE employeedb;
```

Create Employee Table:

```sql
CREATE TABLE employee (
    employeeid INT AUTO_INCREMENT PRIMARY KEY,
    employee_name VARCHAR(255),
    email VARCHAR(255),
    salary DOUBLE,
    department_id INT
);
```

Insert Sample Employee Records:

```sql
INSERT INTO employee
(employee_name, email, salary, department_id)
VALUES
('Rahul Sharma', 'rahul@gmail.com', 45000, 1),
('Priya Patil', 'priya@gmail.com', 55000, 2),
('Amit Joshi', 'amit@gmail.com', 60000, 1),
('Sneha Deshmukh', 'sneha@gmail.com', 50000, 3);
```

Retrieve Employee Records:

```sql
SELECT * FROM employee;
```

Find Employee by ID:

```sql
SELECT * FROM employee
WHERE employeeid = 1;
```

Find Employee by Department ID:

```sql
SELECT * FROM employee
WHERE department_id = 1;
```

### 6.3 Department Database Schema

**Database:** `departmentdb`

**Table:** `department`

The Department table stores department information, including department name and location.

#### Department Table Structure

| Column Name | Data Type | Constraint | Description |
|---|---|---|---|
| departmentid | INT | Primary Key, Auto Increment | Unique department ID |
| department_Name | VARCHAR(255) | - | Department name |
| location | VARCHAR(255) | - | Department location |

#### SQL Queries

Select Department Database:

```sql
USE departmentdb;
```

Create Department Table:

```sql
CREATE TABLE department (
    departmentid INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(255),
    location VARCHAR(255)
);
```

Insert Sample Department Records:

```sql
INSERT INTO department
(department_name, location)
VALUES
('IT', 'Nashik'),
('HR', 'Pune'),
('Finance', 'Mumbai');
```

Retrieve Department Records:

```sql
SELECT * FROM department;
```

Find Department by ID:

```sql
SELECT * FROM department
WHERE departmentid = 1;
```

Find Department by Name:

```sql
SELECT * FROM department
WHERE department_name = 'IT';
```

Find Department by Location:

```sql
SELECT * FROM department
WHERE location = 'Nashik';
```

### 6.4 Database Relationship and Inter-Service Communication

The Employee and Department Microservices maintain separate databases.

The Employee table stores `department_id` as a reference to the corresponding department ID in the Department Microservice.

**Logical relationship:**

```text
       Employee Microservice
       Database: employeedb

       +----------------------+
       |       employee       |
       +----------------------+
       | employeeid (PK)      |
       | employee_name        |
       | email                |
       | salary               |
       | department_id        |
       +----------------------+
                 |
                 | department_id
                 |
                 | REST API Communication
                 | Using RestTemplate
                 v
       Department Microservice
       Database: departmentdb

       +----------------------+
       |      department      |
       +----------------------+
       | departmentid (PK)    |
       | department_name      |
       | location             |
       +----------------------+
```

**Important points:**

- Employee and Department tables belong to different databases.
- `department_id` in the Employee table stores the department identifier.
- No cross-database foreign key constraint is created.
- Employee Microservice uses RestTemplate to fetch department details from Department Microservice.
- Employee and Department information is combined using DTOs.

### 6.5 Verify Database Tables

Check Employee Database:

```sql
USE employeedb;

SHOW TABLES;

DESC employee;

SELECT * FROM employee;
```

Check Department Database:

```sql
USE departmentdb;

SHOW TABLES;

DESC department;

SELECT * FROM department;
```

### 6.6 Database Configuration in Spring Boot

**Employee Microservice – application.properties**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employeedb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

**Department Microservice – application.properties**

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/departmentdb
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Replace `YOUR_PASSWORD` with your MySQL password.

**Note:** Hibernate can automatically create or update entity tables when `spring.jpa.hibernate.ddl-auto=update` is configured. The SQL `CREATE TABLE` statements above are provided for documentation and manual database setup.

### 6.7 Spring Security – Custom Database Tables

Implemented Spring Security using custom MySQL tables for user authentication and role management.

**Authentication approach:** Database-based authentication using custom tables.

#### Members Table

Stores user login credentials and account status.

```sql
CREATE TABLE members (
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL
);
```

#### Roles Table

Stores roles assigned to users.

```sql
CREATE TABLE roles (
    username VARCHAR(50) NOT NULL,
    authority VARCHAR(50) NOT NULL,
    FOREIGN KEY (username) REFERENCES members(username)
);
```

#### Sample Records

```sql
INSERT INTO members (username, password, enabled)
VALUES
('admin', 'encoded_password', true),
('employee', 'encoded_password', true);

INSERT INTO roles (username, authority)
VALUES
('admin', 'ROLE_ADMIN'),
('employee', 'ROLE_EMPLOYEE');
```

**Note:** Passwords must be stored using BCrypt hashing, not as plain text.

#### Database Relationship

```text
       MEMBERS
   +------------------+
   | username (PK)    |
   | password         |
   | enabled          |
   +------------------+
           |
           | One-to-Many
           |
           v
         ROLES
   +------------------+
   | username (FK)    |
   | authority        |
   +------------------+
```

#### Implemented Security Concepts

- Custom database tables for authentication.
- User credentials stored in MySQL.
- Role management using the roles table.
- Spring Security authentication.
- HTTP Basic Authentication.
- Security configuration using SecurityFilterChain.

**Database:** Custom authentication tables in the respective microservice database.

#### Planned Security Features

- Username and password authentication.
- Spring Security configuration using `SecurityFilterChain`.
- HTTP Basic Authentication.
- Role-based authorization using authorities such as `ROLE_ADMIN` and `ROLE_EMPLOYEE`.

**Current Implementation Status:**

Spring Security is planned with `InMemoryUserDetailsManager` for the initial implementation. The `members` and `roles` database tables are documented as a future database-authentication enhancement and are not currently required.

## Running the Project

Follow the steps below to run the complete backend application.

1. Start MySQL Server.
2. Start Eureka Server.
3. Start Department Microservice.
4. Start Employee Microservice.
5. Start API Gateway.

Verify that the services are registered successfully through the Eureka dashboard:

`http://localhost:8761/`

Once all services are running, test the APIs using Postman.

## Upcoming Implementations

The following features are planned for future development:

- RestClient for inter-service communication.
- OpenFeign Client for declarative REST communication.
- Spring Cloud LoadBalancer.
- Spring Security with basic authentication.
- Unit testing using JUnit and Mockito.
- React.js frontend with Bootstrap.

## Future Enhancements

- JWT-based authentication and authorization.
- Role-based access control.
- Centralized exception handling.
- API documentation using Swagger/OpenAPI.

## Learning Objectives

This project demonstrates practical implementation of:

- Microservices architecture.
- Independent services and databases.
- RESTful API development.
- Inter-service communication.
- Service discovery using Eureka.
- API Gateway using Spring Cloud Gateway WebFlux.
- Spring Data JPA and MySQL integration.
- Backend application development using Spring Boot.

---

**Project Status:** Employee and Department Microservices, Eureka Service Discovery, RestTemplate communication and API Gateway have been implemented. Additional backend features and frontend development are planned.
