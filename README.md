# Student Management REST API

A Java backend application for managing student records using Spring Boot, Spring Data JPA and PostgreSQL. The project demonstrates REST API development, constructor-based dependency injection, layered architecture and relational data persistence.

## Features

- Create, retrieve, update and delete student records.
- Retrieve all students or search for a student by ID.
- Persist student information in PostgreSQL using JPA.
- Separate HTTP handling, service logic and data access.

## Technology stack

| Technology | Purpose |
|---|---|
| Java 17 | Application language |
| Spring Boot 4.1.1 | Framework (version declared in `pom.xml`) |
| Spring MVC | REST endpoints |
| Spring Data JPA / Hibernate | Data access and ORM |
| PostgreSQL | Persistent storage |
| Maven | Dependency management and build |
| JUnit / Spring Boot Test | Application context smoke test |

## Architecture

```mermaid
flowchart TD
    A[HTTP Client / Postman] --> B[StudentController]
    B --> C[StudentService]
    C --> D[StudentRepository]
    D --> E[PostgreSQL: students table]
    F[Student entity] -. JPA mapping .-> E
```

- `StudentController`: maps HTTP requests to service methods.
- `StudentService`: handles CRUD operations and updates existing student fields.
- `StudentRepository`: extends `JpaRepository<Student, String>` to provide persistence operations.
- `Student`: JPA entity mapped to the `students` table.

## Project structure

```text
SpringBoot CRUD/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/example/demo/
    │   │   ├── DemoApplication.java
    │   │   ├── controller/StudentController.java
    │   │   ├── service/StudentService.java
    │   │   ├── repository/StudentRepository.java
    │   │   └── entity/Student.java
    │   └── resources/application.properties
    └── test/java/com/example/demo/
        └── DemoApplicationTests.java
```

## Getting started

### Prerequisites

- JDK 17
- Maven installed locally
- PostgreSQL running locally
- Git
- Postman or another HTTP client (optional)

### 1. Clone the repository

```bash
git clone https://github.com/rohit-khola/SpringBoot-CRUD-operation-Project.git
cd "SpringBoot-CRUD-operation-Project/SpringBoot CRUD"
```

### 2. Create the database

Execute the following in PostgreSQL (for example, using pgAdmin or psql):

```sql
CREATE DATABASE temp;
```

### 3. Configure the database

The application expects PostgreSQL on port 5432. Set your own credentials using environment variables. Recommended replacement for `src/main/resources/application.properties`:

```properties
spring.application.name=demo
spring.datasource.url=${DB_URL:jdbc:postgresql://localhost:5432/temp}
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD}
spring.jpa.hibernate.ddl-auto=update
```

In Windows PowerShell:

```powershell
$env:DB_PASSWORD = "your-local-password"
mvn spring-boot:run
```

On Linux/macOS:

```bash
export DB_PASSWORD='your-local-password'
mvn spring-boot:run
```

If your username or URL differs, set `DB_USERNAME` or `DB_URL` as well. The database user must have permission to create/update tables. Hibernate's `update` setting is intended here for local development.

The default application URL is `http://localhost:8080`.

## REST API endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/student` | Save a student record |
| GET | `/student` | Retrieve all students |
| GET | `/student/{id}` | Retrieve a student by ID |
| PUT | `/student/{id}` | Update an existing student's details |
| DELETE | `/student/{id}` | Delete a student by ID |

### Student data model

| Field | Java type | Description |
|---|---|---|
| `id` | String | Primary key, supplied by client |
| `name` | String | Student name |
| `course` | String | Course name |
| `department` | String | Department name |

### Example requests

The following examples are intended for manual testing with Postman. For POST and PUT, select **Body → raw → JSON** and set `Content-Type: application/json`.

**Create student** — `POST http://localhost:8080/student`

```json
{
  "id": "S101",
  "name": "Aarav Sharma",
  "course": "B.E.",
  "department": "Computer Science"
}
```

**Read students** — `GET http://localhost:8080/student`

**Read one student** — `GET http://localhost:8080/student/S101`

**Update student** — `PUT http://localhost:8080/student/S101`

```json
{
  "name": "Aarav Sharma",
  "course": "B.Tech",
  "department": "Computer Science"
}
```

The update uses the ID in the URL, preserving the existing primary key. Send all three editable fields because the service replaces their values directly.

**Delete student** — `DELETE http://localhost:8080/student/S101`

### Current API behavior

- POST delegates to JPA `save`, so an existing ID may update an existing record rather than produce a duplicate-ID error.
- Read-by-ID and update use `findById(...).orElseThrow()`; custom 404 handling is not implemented.
- Successful controller methods use default HTTP response statuses rather than explicit 201/204 responses.
- The entity is used directly as the request and response model.

## Testing

```bash
mvn test
```

The repository includes a `@SpringBootTest` context-loading test. A configured PostgreSQL connection may be required. Endpoint-specific automated tests are not currently included. The example requests above are documentation examples, not recorded test results.

## Future improvements

- DTOs and request validation
- Global exception handling and explicit HTTP status codes
- Pagination, sorting and filtering
- Authentication and authorization with Spring Security
- Controller and service tests
- Database migrations and containerized local setup

This project is a learning-oriented backend implementation, not a production-ready secured API.

## Author

Rohit Yadav — [GitHub](https://github.com/rohit-khola)
