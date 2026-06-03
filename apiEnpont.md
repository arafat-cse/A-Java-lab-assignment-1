# Student Management API Endpoints

Base URL:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Add a Student

```http
POST /api/students
Content-Type: application/json
```

Example request body:

```json
{
  "id": 101,
  "name": "Arafat Rahman",
  "department": "CSE",
  "cgpa": 3.85
}
```

## View All Students

Uses `Iterator` internally.

```http
GET /api/students
```

## Sort Students by ID

Uses `Comparable<Student>`.

```http
GET /api/students/sort/id
```

## Sort Students by CGPA Descending

Uses `Comparator`.

```http
GET /api/students/sort/cgpa
```

## Unique Departments

Uses `HashSet`.

```http
GET /api/students/departments
```

## Last Three Added Students

Uses `Stack`.

```http
GET /api/students/recent
```

## Peek Last Added Student

Returns the top student from the stack without removing it.

```http
GET /api/students/recent/peek
```

## Pop Last Added Student

Returns and removes the top student from the recent-student stack.

```http
POST /api/students/recent/pop
```

## Save Students to File

Serializes the `ArrayList<Student>` into `data/students.ser`.

```http
POST /api/students/save
```

## Load Students from File

Deserializes students from `data/students.ser` and restores the in-memory list.

```http
POST /api/students/load
```

## Suggested Postman Test Flow

1. Add at least four students with `POST /api/students`.
2. Call `GET /api/students` to view all students.
3. Call `GET /api/students/sort/id`.
4. Call `GET /api/students/sort/cgpa`.
5. Call `GET /api/students/departments`.
6. Call `GET /api/students/recent` to show only the last three added students.
7. Call `GET /api/students/recent/peek`.
8. Call `POST /api/students/recent/pop`.
9. Call `POST /api/students/save`.
10. Restart the app, then call `POST /api/students/load`.
