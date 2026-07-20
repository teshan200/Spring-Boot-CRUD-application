# Part 02 — Spring Boot Student CRUD API

**Module:** IN2201 - Software Engineering  
**Student:** Teshan Pamodya  
**Registration Number:** 245097F  

---

## Overview

A RESTful CRUD API built with **Spring Boot 3.2** and **Apache Maven**, backed by a **SQLite** file database via Spring Data JPA.  
The domain entity is **Student** (fields: `id`, `name`, `email`, `course`, `year`).

---

## Project Structure

```
part02-spring-crud/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/teshan/studentapi/
    │   │   ├── StudentApiApplication.java   ← entry point
    │   │   ├── controller/
    │   │   │   └── StudentController.java   ← REST endpoints
    │   │   ├── service/
    │   │   │   └── StudentService.java      ← business logic
    │   │   ├── repository/
    │   │   │   └── StudentRepository.java   ← data access (JPA)
    │   │   ├── model/
    │   │   │   └── Student.java             ← JPA entity
    │   │   └── exception/
    │   │       └── StudentNotFoundException.java
    │   └── resources/
    │       └── application.properties       ← datasource + JPA config
    └── test/
        └── java/com/teshan/studentapi/
            └── StudentApiApplicationTests.java
```

---

## REST API Endpoints

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| `POST` | `/api/students` | Create a new student | 201 Created |
| `GET` | `/api/students` | Retrieve all students | 200 OK |
| `GET` | `/api/students/{id}` | Retrieve a student by ID | 200 OK / 404 Not Found |
| `PUT` | `/api/students/{id}` | Update a student | 200 OK / 404 Not Found |
| `DELETE` | `/api/students/{id}` | Delete a student | 204 No Content / 404 Not Found |

---

## Maven Commands

```bash
# Clean previous build artefacts
mvn clean

# Compile source code
mvn compile

# Run the test suite
mvn test

# Package into an executable JAR
mvn package

# Install artefact into local Maven repository
mvn install

# Start the application (runs on http://localhost:8080)
mvn spring-boot:run
```

---

## Sample API Usage (curl)

```bash
# Create a student
curl -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Teshan Pamodya","email":"teshan@example.com","course":"Software Engineering","year":2}'

# Get all students
curl http://localhost:8080/api/students

# Get student with id=1
curl http://localhost:8080/api/students/1

# Update student with id=1
curl -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Teshan Pamodya","email":"teshan@example.com","course":"IT","year":3}'

# Delete student with id=1
curl -X DELETE http://localhost:8080/api/students/1
```

---

## Requirements

- Java 17+
- Apache Maven 3.6+
- No external database installation needed (SQLite file `students.db` is created automatically)
