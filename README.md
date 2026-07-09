# 🏥 Hospital Management System

A secure and scalable **Hospital Management System** built with **Spring Boot** that provides REST APIs for managing patients, doctors, appointments, insurance, authentication, and role-based authorization.

The project demonstrates modern backend development practices including **Spring Security**, **JWT Authentication**, **OAuth2 Login**, **Spring Data JPA**, **Hibernate**, **PostgreSQL**, and **RESTful API design**.

---

## ✨ Features

### Authentication & Authorization

* User Registration
* User Login
* JWT Authentication
* OAuth2 Login

    * Google
    * GitHub
* BCrypt Password Encryption
* Stateless Authentication
* Role-Based Access Control (RBAC)
* Permission-Based Authorization
* Method-Level Security (`@Secured`, `@PreAuthorize`)

---

## Hospital Modules

### Patient Management

* Register patients
* View patient profile
* Retrieve paginated patient list
* Blood group management

### Doctor Management

* View all doctors
* Onboard new doctors
* Assign doctor role to existing users

### Appointment Management

* Create appointments
* View doctor's appointments
* Reassign appointments
* Maintain patient-doctor relationships

### Insurance Management

* Assign insurance to patients
* Remove insurance from patients
* One-to-One entity relationship management

### Department Management

* Manage departments
* Assign doctors to departments
* Department head support

---

# 🛠 Technology Stack

| Category              | Technology                  |
| --------------------- | --------------------------- |
| Language              | Java 21                     |
| Framework             | Spring Boot 3.5.x           |
| Build Tool            | Maven                       |
| Database              | PostgreSQL                  |
| ORM                   | Hibernate / Spring Data JPA |
| Security              | Spring Security 6           |
| Authentication        | JWT + OAuth2                |
| Object Mapping        | ModelMapper                 |
| Boilerplate Reduction | Lombok                      |
| Testing               | JUnit 5, Spring Boot Test   |

---

# 📦 Maven Dependencies

* Spring Boot Starter Web
* Spring Boot Starter Data JPA
* Spring Boot Starter Security
* Spring Boot OAuth2 Client
* PostgreSQL Driver
* ModelMapper
* Lombok
* JJWT
* Spring Boot Test

---

# 🏗 Project Architecture

```
Client
   │
REST API
   │
Controllers
   │
Services
   │
Repositories
   │
PostgreSQL Database
```

The project follows a layered architecture:

* Controller Layer
* Service Layer
* Repository Layer
* Entity Layer
* DTO Layer
* Security Layer

---

# 📁 Project Structure

```
src
 ├── config
 ├── controller
 ├── dto
 ├── entity
 │     └── type
 ├── error
 ├── repository
 ├── security
 ├── service
 └── HospitalManagementApplication.java
```

---

# 🗄 Database Entities

* User
* Patient
* Doctor
* Appointment
* Department
* Insurance

### Relationships

* User ↔ Patient (One-to-One)
* User ↔ Doctor (One-to-One)
* Patient ↔ Insurance (One-to-One)
* Patient → Appointment (One-to-Many)
* Doctor → Appointment (One-to-Many)
* Doctor ↔ Department (Many-to-Many)

---

# 🔐 Security

## JWT Authentication

After successful login, a JWT access token is generated.

Include the token in every protected request:

```http
Authorization: Bearer <JWT_TOKEN>
```

---

## OAuth2 Login

Supported providers:

* Google
* GitHub

The OAuth2 flow automatically:

* Authenticates the user
* Creates a new account if required
* Generates a JWT token
* Returns a JSON response

---

## Roles

* ADMIN
* DOCTOR
* PATIENT

---

## Permissions

* patient:read
* patient:write
* appointment:read
* appointment:write
* appointment:delete
* user:manage
* report:view

---

# 📡 REST API

## Authentication

| Method | Endpoint              |
| ------ | --------------------- |
| POST   | `/api/v1/auth/signup` |
| POST   | `/api/v1/auth/login`  |

---

## Public

| Method | Endpoint                 |
| ------ | ------------------------ |
| GET    | `/api/v1/public/doctors` |

---

## Admin

| Method | Endpoint                         |
| ------ | -------------------------------- |
| GET    | `/api/v1/admin/patients`         |
| POST   | `/api/v1/admin/onBoardNewDoctor` |

---

## Patient

| Method | Endpoint                        |
| ------ | ------------------------------- |
| GET    | `/api/v1/patients/profile`      |
| POST   | `/api/v1/patients/appointments` |

---

## Doctor

| Method | Endpoint                       |
| ------ | ------------------------------ |
| GET    | `/api/v1/doctors/appointments` |

---

# 🗃 Repository Features

The project demonstrates multiple Spring Data JPA features:

* Derived Query Methods
* JPQL
* Native SQL Queries
* DTO Projection
* Pagination
* Sorting
* Fetch Join
* Custom Update Queries
* Transaction Management

---

# ⚙ Configuration

Default application configuration:

* Context Path: `/api/v1`
* Database: PostgreSQL
* Hibernate DDL: `create`
* SQL Logging Enabled
* JWT Authentication Enabled
* OAuth2 Authentication Enabled

> **Important:** Do not commit real database passwords, JWT secrets, or OAuth client credentials to a public repository. Replace them with environment variables or placeholders before publishing.

---

# 🚀 Getting Started

## Prerequisites

* Java 21
* Maven 3.9+
* PostgreSQL

## Clone the Repository

```bash
git clone https://github.com/<your-username>/hospital-management-system.git
cd hospital-management-system
```

## Configure Database

Create a PostgreSQL database:

```sql
CREATE DATABASE hospitalDB;
```

Update your application configuration with your database credentials.

## Build the Project

```bash
mvn clean install
```

## Run the Application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080/api/v1
```

---

# 🧪 Testing

Run all tests:

```bash
mvn test
```

Current integration tests cover:

* Spring Boot context loading
* Patient repository queries
* Pagination and sorting
* JPQL and native queries
* Insurance assignment/removal
* Entity relationships

---

# 📈 Future Enhancements

* Swagger / OpenAPI documentation
* Email notifications
* Appointment cancellation and rescheduling
* Medical records management
* Prescription module
* Billing and payments
* File upload for reports
* Docker support
* CI/CD pipeline
* Flyway or Liquibase database migrations
* Redis caching
* API rate limiting
* Kubernetes deployment

---

# 👨‍💻 Author

**Satyam Kumar**

Backend Developer | Java | Spring Boot | Spring Security | PostgreSQL

---

## 📄 License

This project is licensed under the **MIT License**. See the `LICENSE` file for more details.

Copyright (c) 2026 Satyam Kumar
