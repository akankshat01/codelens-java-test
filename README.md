# Employee Management System

## Project Overview
A console-based Employee Management System developed using Core Java. This project demonstrates object-oriented programming concepts and basic application development.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Exception Handling
- Git and GitHub

## Features
1. Add a new employee
2. Display all employees
3. Search employee by ID
4. Update employee salary
5. Delete an employee
6. Calculate annual salary
7. Calculate employee bonus
8. Validate employee details and prevent duplicate IDs

## Project Structure
```text
src/
└── employee/
    ├── Employee.java
    ├── EmployeeRepository.java
    ├── EmployeeService.java
    └── EmployeeManagementApp.java
```

## How to Run

Compile:

```bash
javac -d out src/employee/*.java
```

Run:

```bash
java -cp out employee.EmployeeManagementApp
```

## Note
Employee records are stored in memory using ArrayList. Data is not persisted after the application exits.