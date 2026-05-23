# Student CRUD - Spring Boot REST API

A RESTful API for managing students built with Spring Boot, following a clean layered architecture.

---

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Maven
- In-Memory Storage (HashMap)

---

## Project Structure

```
src/main/java/com/student/
├── Main.java                          # Spring Boot entry point
├── presentation/
│   └── controller/
│       └── StudentController.java     # REST endpoints
├── application/
│   ├── dto/
│   │   └── StudentDTO.java            # Data Transfer Object
│   └── service/
│       └── StudentService.java        # Business logic
├── domain/
│   ├── model/
│   │   └── Student.java               # Core entity
│   └── repository/
│       └── StudentRepository.java     # Repository interface
└── infrastructure/
    └── repository/
        └── InMemoryStudentRepository.java  # In-memory implementation
```

---

## Architecture Flow

```
Postman / HTTP Client
        │
        ▼
┌─────────────────────┐
│  StudentController  │  ← Presentation Layer (REST)
│  @RestController    │    Receives HTTP requests, returns HTTP responses
└────────┬────────────┘
         │  uses StudentDTO
         ▼
┌─────────────────────┐
│   StudentService    │  ← Application Layer (Business Logic)
│   @Service          │    Maps DTO ↔ Entity, delegates to repository
└────────┬────────────┘
         │  uses Student (entity)
         ▼
┌─────────────────────┐
│  StudentRepository  │  ← Domain Layer (Interface)
│  <<interface>>      │    Defines contract for data operations
└────────┬────────────┘
         │
         ▼
┌──────────────────────────────┐
│  InMemoryStudentRepository   │  ← Infrastructure Layer (Implementation)
│  @Repository                 │    Stores data in a HashMap in memory
└──────────────────────────────┘
```

### Request Lifecycle Example (Create Student)

```
POST /students
      │
      ▼
StudentController.create(@RequestBody StudentDTO)
      │
      ▼
StudentService.create(dto)
  → converts DTO → Student entity
  → calls repository.save(student)
      │
      ▼
InMemoryStudentRepository.save(student)
  → assigns auto-incremented ID
  → stores in HashMap
      │
      ▼
Returns Student → StudentService converts to DTO → Controller returns 200 OK with StudentDTO
```

---

## Running the Application

### Prerequisites
- Java 17+
- Maven installed (`brew install maven`)

### Start the server

```bash
mvn spring-boot:run
```

Server runs at: `http://localhost:8080`

---

## API Endpoints

| Method | Endpoint            | Description        |
|--------|---------------------|--------------------|
| POST   | `/students`         | Create a student   |
| GET    | `/students`         | Get all students   |
| GET    | `/students/{id}`    | Get student by ID  |
| PUT    | `/students/{id}`    | Update a student   |
| DELETE | `/students/{id}`    | Delete a student   |

---

## Postman Requests

### 1. Create Student

```
Method : POST
URL    : http://localhost:8080/students
Headers: Content-Type: application/json
```

Request Body:
```json
{
  "name": "Alice",
  "age": 20,
  "email": "alice@example.com"
}
```

Response `200 OK`:
```json
{
  "id": 1,
  "name": "Alice",
  "age": 20,
  "email": "alice@example.com"
}
```

---

### 2. Get All Students

```
Method : GET
URL    : http://localhost:8080/students
```

Response `200 OK`:
```json
[
  {
    "id": 1,
    "name": "Alice",
    "age": 20,
    "email": "alice@example.com"
  },
  {
    "id": 2,
    "name": "Bob",
    "age": 22,
    "email": "bob@example.com"
  }
]
```

---

### 3. Get Student by ID

```
Method : GET
URL    : http://localhost:8080/students/1
```

Response `200 OK`:
```json
{
  "id": 1,
  "name": "Alice",
  "age": 20,
  "email": "alice@example.com"
}
```

Response `404 Not Found` (if ID doesn't exist)

---

### 4. Update Student

```
Method : PUT
URL    : http://localhost:8080/students/1
Headers: Content-Type: application/json
```

Request Body:
```json
{
  "name": "Alice Updated",
  "age": 21,
  "email": "alice.updated@example.com"
}
```

Response `200 OK`:
```json
{
  "id": 1,
  "name": "Alice Updated",
  "age": 21,
  "email": "alice.updated@example.com"
}
```

---

### 5. Delete Student

```
Method : DELETE
URL    : http://localhost:8080/students/1
```

Response `204 No Content` (success)

Response `404 Not Found` (if ID doesn't exist)

---

## Student Model

| Field | Type   | Description          |
|-------|--------|----------------------|
| id    | int    | Auto-generated ID    |
| name  | String | Student's full name  |
| age   | int    | Student's age        |
| email | String | Student's email      |

---

## Notes

- Data is stored **in-memory** — all data is lost when the server restarts.
- IDs are auto-incremented starting from `1`.
- To persist data, replace `InMemoryStudentRepository` with a JPA/database implementation.
