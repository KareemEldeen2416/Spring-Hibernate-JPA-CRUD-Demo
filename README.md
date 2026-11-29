# Spring-Hibernate-JPA-CRUD-Demo

A Spring Boot training demo application demonstrating how to perform **CRUD (Create, Read, Update, Delete)** operations against a MySQL database using **Hibernate / Jakarta Persistence (JPA)** and the **DAO (Data Access Object)** pattern.

## What This Project Does

This project models an `Employee` entity mapped to a MySQL `employee` table and executes database operations through a custom `EmployeeDAO` layer backed by JPA's `EntityManager`.

On application startup, a `CommandLineRunner` bean (`clrunner`) runs in the console to demonstrate the full lifecycle of database operations:
- **Create**: Persists new `Employee` records (`firstName`, `lastName`, `email`) with auto-generated IDs.
- **Read**: Retrieves a single employee by `id`, fetches all employees, or queries employees matching a specific `lastName` using JPQL.
- **Update**: Modifies an existing employee's details and merges the changes into the database.
- **Delete**: Removes an individual employee by `id` or deletes all records in the `employee` table in bulk.

> **Note:** In `SpringHibernateJpaCrudDemoApplication.java`, `deleteAllEmployees(employeeDAO)` is currently active while the other demo calls inside `clrunner` are commented out so individual operations can be uncommented and tested one at a time.

## Tech Stack

- **Java**: 25
- **Spring Boot**: 4.1.2
  - `spring-boot-starter-data-jpa` (Hibernate / Jakarta Persistence)
  - `spring-boot-starter-webmvc`
  - `spring-boot-devtools`
- **Database**: MySQL (`mysql-connector-j`)
- **Build Tool**: Maven (with Maven Wrapper `mvnw` / `mvnw.cmd`)

## Project Structure

```text
Spring-Hibernate-JPA-CRUD-Demo/
├── README.md
└── Spring-Hibernate-JPA-CRUD-Demo/
    ├── mvnw / mvnw.cmd
    ├── pom.xml
    └── src/main/
        ├── java/com/kareemeldeen/Spring_Hibernate_JPA_CRUD_Demo/
        │   ├── SpringHibernateJpaCrudDemoApplication.java   # Entry point & CommandLineRunner CRUD demo
        │   ├── dao/
        │   │   ├── EmployeeDAO.java                         # DAO interface defining CRUD operations
        │   │   └── EmployeeDAOImpl.java                     # EntityManager-based DAO implementation
        │   └── entity/
        │       └── Employee.java                            # JPA @Entity mapped to the `employee` table
        └── resources/
            └── application.properties                       # MySQL datasource & server port config
```

## Implemented DAO Operations

| Method | Operation | Details |
| --- | --- | --- |
| `save(Employee employee)` | Create | Persists a new employee (`@Transactional`) |
| `findById(int id)` | Read | Finds an employee by primary key `id` |
| `findAll()` | Read | Returns all employees (`from Employee`) |
| `findByLastName(String lastName)` | Read | Queries employees by `lastName` (`from Employee where lastName=:data`) |
| `update(Employee employee)` | Update | Merges changes to an existing employee (`@Transactional`) |
| `delete(int id)` | Delete | Finds and removes an employee by `id` (`@Transactional`) |
| `deleteAll()` | Delete | Deletes all rows and returns the deleted row count (`@Transactional`) |

## Prerequisites & Database Setup

1. **JDK 25** installed and configured.
2. **MySQL Server** running locally on port `3306`.
3. Create the `employee_directory` database, user, and `employee` table matching `application.properties`:

```sql
CREATE DATABASE IF NOT EXISTS `employee_directory`;
USE `employee_directory`;

CREATE TABLE IF NOT EXISTS `employee` (
  `id` int NOT NULL AUTO_INCREMENT,
  `first_name` varchar(45) DEFAULT NULL,
  `last_name` varchar(45) DEFAULT NULL,
  `email` varchar(45) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=latin1;
```

Default datasource properties configured in `application.properties`:
- **URL**: `jdbc:mysql://localhost:3306/employee_directory`
- **Username**: `springstudent`
- **Password**: `springstudent`
- **Server Port**: `3030`

## How to Run

1. Navigate into the Maven project directory:
   ```bash
   cd Spring-Hibernate-JPA-CRUD-Demo
   ```

2. Uncomment the CRUD operations you want to run inside `clrunner` in `SpringHibernateJpaCrudDemoApplication.java`.

3. Run the application with the Maven Wrapper:
   - **Windows (PowerShell / CMD)**:
     ```powershell
     .\mvnw.cmd spring-boot:run
     ```
   - **macOS / Linux**:
     ```bash
     ./mvnw spring-boot:run
     ```
