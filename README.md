# Employee Management System – Microservices Architecture

A backend project built using **Spring Boot and Spring Cloud Microservices** to manage employee and department information. The system follows a microservices architecture where Employee and Department services operate independently and communicate with each other.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Spring Cloud Netflix Eureka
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

- Create a new employee.
- Retrieve all employees.
- Retrieve an employee using employee ID.
- Update employee details.
- Delete an employee.
- Search employee using email.
- Search employee using name.
- Search employees using salary.
- Retrieve employee details along with department information.
- Retrieve all employees along with their department information.

**Database:** `employeedb`

**Base URL:** `http://localhost:8081`

### 2. Department Microservice

- Create a new department.
- Retrieve all departments.
- Retrieve department using department ID.
- Update department details.
- Delete department.
- Additional department search operations.

**Database:** `departmentdb`

**Base URL:** `http://localhost:8082`

### 3. Service Discovery – Eureka Server

Implemented Netflix Eureka Server for service registration and discovery.

- Eureka Server is configured on port `8761`.
- Employee Microservice registers with Eureka.
- Department Microservice registers with Eureka.
- API Gateway registers with Eureka.
- Registered services can be monitored through the Eureka dashboard.

**Eureka Dashboard:**

`http://localhost:8761/`

### 4. Inter-Service Communication – RestTemplate

Implemented communication between Employee and Department Microservices using RestTemplate.

Features:

- Fetch department information using department ID.
- Combine employee and department information.
- Retrieve all employees along with their respective department details.

The Employee Microservice communicates with the Department Microservice to retrieve department information.

### 5. API Gateway – Spring Cloud Gateway (WebFlux)

Implemented Spring Cloud API Gateway using the reactive WebFlux architecture.

The gateway acts as a single entry point for accessing the microservices.

**Gateway URL:** `http://localhost:8080`

Current routing configuration:

| Service | Gateway Route |
|---|---|
| Employee Service | `/api/employees/**` |
| Department Service | `/api/departments/**` |

The gateway currently uses direct service URLs for routing.

## API Endpoints

### Employee APIs

Base URL: `http://localhost:8081/api`

| HTTP Method | Endpoint | Operation |
|---|---|---|
| POST | `/employees` | Add employee |
| GET | `/employees` | Get all employees |
| GET | `/employees/{id}` | Get employee by ID |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |
| GET | `/employees/email/{email}` | Search by email |
| GET | `/employees/empname/{name}` | Search by name |
| GET | `/employees/empsalary/{salary}` | Search by salary |
| GET | `/employees/dept/{id}` | Get employee with department |
| GET | `/employees/dept` | Get all employees with departments |

### Department APIs

Base URL: `http://localhost:8082`

Use the Department Controller's configured request mapping for the department CRUD endpoints.

## Running the Project

Start the applications in the following order:

1. Start MySQL Server.
2. Start Eureka Server.
3. Start Department Microservice.
4. Start Employee Microservice.
5. Start API Gateway.

Verify service registration at:

`http://localhost:8761/`

Once all services are running, test the APIs using Postman.

## API Access Through Gateway

Instead of directly accessing individual microservices, requests can be sent through the API Gateway.

Examples:

```text
http://localhost:8080/api/employees
http://localhost:8080/api/employees/1
http://localhost:8080/api/departments
```

## Upcoming Implementations

The following features are planned but are not yet implemented:

- RestClient for inter-service communication.
- OpenFeign Client for declarative REST communication.
- Spring Cloud LoadBalancer.
- Spring Security with basic authentication.
- Unit testing using JUnit and Mockito.
- JWT authentication (future enhancement).
- React.js frontend with Bootstrap.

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

**Project Status:** Backend microservices, service discovery, RestTemplate communication and API Gateway implemented. Further enhancements are in progress.
