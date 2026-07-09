# Employee Management System

A full-stack Employee Management System built using Spring Boot and MySQL following MVC architecture.

## Technology Stack

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate ORM
- MySQL
- HTML5
- CSS
- JavaScript

## Features

- Create Employee
- View Employees
- Update Employee
- Delete Employee
- Form Validation
- Exception Handling
- REST API Architecture


## Architecture

Client
 ↓
Controller
 ↓
Service
 ↓
Repository
 ↓
Hibernate
 ↓
MySQL


## REST APIs

POST /employees

Create new employee


GET /employees

Fetch all employees


GET /employees/{id}

Fetch employee by ID


PUT /employees/{id}

Update employee


DELETE /employees/{id}

Delete employee
