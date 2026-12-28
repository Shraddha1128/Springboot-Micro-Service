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
