# 🎓 University Backend - Spring Boot REST API

Backend application for the university management system.

## 📋 Stack

- Spring Boot 3.2.0
- Spring Data JPA
- H2 in-memory database
- REST API with CORS enabled
- JUnit 5 + MockMvc test suite (51 tests)

## 🚀 Running

### Prerequisites
- Java 17 or newer
- Maven (or use the included Maven wrapper)

### Steps

```bash
# Run the tests
./mvnw test

# Start the application
./mvnw spring-boot:run
```

On Windows use `mvnw.cmd test` / `mvnw.cmd spring-boot:run`.

The backend is available at: **http://localhost:8080**

## 📡 API endpoints

### Students
- `GET /api/studenti` - all students
- `GET /api/studenti/{id}` - student by ID
- `POST /api/studenti` - create a student
- `PUT /api/studenti/{id}` - update a student
- `DELETE /api/studenti/{id}` - delete a student
- `GET /api/studenti/brucosi` - first-year students (age 19)
- `GET /api/studenti/najbolji` - best student by GPA
- `GET /api/studenti/search?ime={ime}` - search by name
- `GET /api/studenti/smer/{smerId}` - students of one programme

### Courses
- `GET /api/predmeti` - all courses
- `GET /api/predmeti/{id}` - course by ID
- `POST /api/predmeti` - create a course
- `PUT /api/predmeti/{id}` - update a course
- `DELETE /api/predmeti/{id}` - delete a course
- `GET /api/predmeti/obavezni` - mandatory courses (more than 7 ECTS)
- `GET /api/predmeti/search?naziv={naziv}` - search by title
- `GET /api/predmeti/godina/{godina}` - courses of a study year

### Study programmes and departments
- `GET /api/smerovi` - all study programmes
- `POST /api/smerovi` - create a programme
- `DELETE /api/smerovi/{id}` - delete a programme
- `GET /api/departmani` - all departments
- `POST /api/departmani` - create a department

## 🗄️ H2 console

- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:univerzitetdb`
- Username: `sa`
- Password: (leave empty)

## 📊 Seed data

Loaded automatically at startup:
- 3 departments, 3 study programmes
- 6 students, 7 courses

## 🧪 Tests

```bash
./mvnw test
```

Unit tests cover the model rules (GPA calculation, mandatory course threshold); integration tests use MockMvc against every endpoint, including 404 paths, search and filters. Tests run against a separate H2 database. See `../TESTING.md`.

## 📁 Structure

```
src/
├── main/
│   ├── java/com/univerzitet/
│   │   ├── UniverzitetApplication.java
│   │   ├── config/DataLoader.java
│   │   ├── controller/  (4 REST controllers)
│   │   ├── model/       (4 JPA entities)
│   │   └── repository/  (4 Spring Data repositories)
│   └── resources/application.properties
└── test/
    ├── java/com/univerzitet/
    │   ├── api/         (MockMvc integration tests)
    │   └── model/       (unit tests)
    └── resources/application.properties
```

## ⚙️ Configuration

Edit `src/main/resources/application.properties`:
- Port: `server.port=8080`
- Database: `spring.datasource.url`
- CORS: `spring.web.cors.allowed-origins`
