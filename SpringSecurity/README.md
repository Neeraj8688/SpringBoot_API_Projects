# Spring Security Student Management System

A hands-on Spring Security learning project built with Spring Boot and H2 Database.

## What I Learned

### Spring Security Concepts

* Authentication vs Authorization
* SecurityFilterChain Configuration
* UserDetailsService
* DaoAuthenticationProvider
* PasswordEncoder
* BCrypt Password Encoding
* Basic Authentication
* Securing REST APIs

### Spring Boot Concepts

* REST Controllers
* Dependency Injection
* Service Layer Architecture
* Repository Layer Architecture
* Spring Data JPA
* H2 In-Memory Database

---

## Features

* User Registration
* BCrypt Password Encryption
* Database-Based Authentication
* Student Management APIs
* Protected Endpoints
* H2 Database Integration

---

## Student Management APIs

### Register User

POST `/auth/register`

Request Body:

```json
{
  "username": "neeraj",
  "password": "n@123",
  "role": "USER"
}
```

---

### Add Student

POST `/students`

Authentication Required: YES

Request Body:

```json
{
  "name": "Ravi",
  "course": "CSE",
  "email": "ravi@gmail.com"
}
```

Response:

```json
{
  "id": 1,
  "name": "Ravi",
  "course": "CSE",
  "email": "ravi@gmail.com"
}
```

---

### Get All Students

GET `/students`

Authentication Required: YES

Response:

```json
[
  {
    "id": 1,
    "name": "Ravi",
    "course": "CSE",
    "email": "ravi@gmail.com"
  }
]
```

---

## Authentication Flow

User Login
↓
DaoAuthenticationProvider
↓
UserDetailsService
↓
UserRepository
↓
Database
↓
BCrypt Password Verification
↓
Authentication Success

---

## Project Structure

```text
config/
 └── SecurityConfig.java

controller/
 ├── AuthController.java
 └── StudentController.java

model/
 ├── User.java
 └── Student.java

repo/
 ├── UserRepository.java
 └── StudentRepository.java

service/
 ├── UserService.java
 └── StudentService.java
```

---

## Technologies Used

* Java 21
* Spring Boot
* Spring Security
* Spring Data JPA
* H2 Database
* Maven
* Postman

---

## Future Improvements

* Role-Based Authorization (ADMIN / USER)
* JWT Authentication
* MySQL Integration
* Swagger Documentation
* Update & Delete Student APIs
