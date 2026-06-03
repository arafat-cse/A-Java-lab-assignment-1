# Student Management API

AOOP Assignment 1 project built with Java 17 and Spring Boot. This REST API manages student records using Java Collections, stack operations, validation, and Java object serialization.

## Features

- Add a new student with validation
- View all students using `Iterator`
- Sort students by ID using `Comparable<Student>`
- Sort students by CGPA in descending order using `Comparator`
- Get unique department names using `HashSet`
- Track the last three added students using `Stack`
- Save students to a serialized file
- Load students from the serialized file
- Swagger UI documentation

## Technologies Used

- Java 17
- Spring Boot 3.3.5
- Maven
- Spring Web
- Spring Validation
- Springdoc OpenAPI / Swagger UI

## Project Structure

```text
src/main/java/bd/edu/seu/studentmanagement
+-- StudentManagementApiApplication.java
+-- controller
|   +-- StudentController.java
+-- model
|   +-- Student.java
+-- service
    +-- StudentService.java
```

## Requirements

- JDK 17 or later
- Maven 3.8 or later

## How to Run

From the project root directory, run:

```bash
mvn spring-boot:run
```

The application will start on:

```text
http://localhost:8080
```

Swagger UI is available at:

```text
http://localhost:8080/swagger-ui.html
```

## Student JSON Format

```json
{
  "id": 101,
  "name": "Arafat Rahman",
  "department": "CSE",
  "cgpa": 3.85
}
```

Validation rules:

- `id` must be positive
- `name` is required
- `department` is required
- `cgpa` must be between `0.0` and `4.0`

## API Endpoints

Base URL:

```text
http://localhost:8080
```

### Add a Student

```http
POST /api/students
Content-Type: application/json
```

Example body:

```json
{
  "id": 101,
  "name": "Arafat Rahman",
  "department": "CSE",
  "cgpa": 3.85
}
```

### View All Students

```http
GET /api/students
```

### Sort Students by ID

```http
GET /api/students/sort/id
```

### Sort Students by CGPA Descending

```http
GET /api/students/sort/cgpa
```

### Get Unique Departments

```http
GET /api/students/departments
```

### Get Last Three Added Students

```http
GET /api/students/recent
```

### Peek Last Added Student

```http
GET /api/students/recent/peek
```

### Pop Last Added Student

```http
POST /api/students/recent/pop
```

### Save Students to File

```http
POST /api/students/save
```

Students are saved to:

```text
data/students.ser
```

### Load Students from File

```http
POST /api/students/load
```

Students are loaded from:

```text
data/students.ser
```

## Postman Testing Flow

1. Start the application with `mvn spring-boot:run`.
2. Add at least four students using `POST /api/students`.
3. View all students using `GET /api/students`.
4. Sort by ID using `GET /api/students/sort/id`.
5. Sort by CGPA using `GET /api/students/sort/cgpa`.
6. Check unique departments using `GET /api/students/departments`.
7. Check recent students using `GET /api/students/recent`.
8. Test stack peek using `GET /api/students/recent/peek`.
9. Test stack pop using `POST /api/students/recent/pop`.
10. Save records using `POST /api/students/save`.
11. Restart the application.
12. Load records using `POST /api/students/load`.

## Assignment Concepts Covered

This project demonstrates:

- Java Collections Framework
- `ArrayList`
- `Iterator`
- `Comparable`
- `Comparator`
- `HashSet`
- `Stack`
- Java byte stream based object serialization
- REST API development with Spring Boot

## Notes

- Student data is stored in memory while the application is running.
- Serialized data is persisted in `data/students.ser`.
- Duplicate student IDs are not allowed.
