# 🧪 TESTING - University management project

The project contains automated tests for the backend REST API and a manual QA checklist for the frontend.

## 📊 Test overview

| Type | Number of tests | Tool |
|------|-----------------|------|
| Unit tests (models) | 7 | JUnit 5 |
| Integration tests (REST API) | 44 | Spring Boot Test + MockMvc |
| **Total** | **51** | |

## 🚀 Running the tests

```bash
cd univerzitet-backend
mvn test
```

The result is printed to the console, and detailed reports are in `target/surefire-reports/`.

Running a single class:

```bash
mvn test -Dtest=StudentApiTest
```

> The tests use a separate H2 database (`univerzitetdb-test`) and do not touch development data.
> Every test that changes data runs in a transaction that is rolled back, so tests do not pollute each other.

The same suite runs automatically on every push and pull request through GitHub Actions (`.github/workflows/tests.yml`).

## ✅ What is covered

### Unit tests - `src/test/java/com/univerzitet/model/`

**`StudentTest`** (4 tests)
- Average grade is the arithmetic mean of grades
- Average is 0 when the student has no grades
- Average is 0 when the grade list is `null`
- Average with a single grade

**`PredmetTest`** (3 tests)
- A subject with more than 7 ECTS credits is mandatory
- Boundary value: a subject with exactly 7 ECTS credits is not mandatory
- A subject with fewer than 7 ECTS credits is not mandatory

### Integration tests - `src/test/java/com/univerzitet/api/`

**`StudentApiTest`** (14 tests)
- GET all students, GET by ID, 404 for a missing ID
- POST create, PUT update, PUT 404, DELETE, DELETE 404
- GET `/brucosi` (only students aged 19)
- GET `/najbolji` (student with the highest average grade)
- GET `/search` (matching, case insensitivity, empty list)
- GET `/smer/{smerId}` (filtering by study programme)

**`PredmetApiTest`** (12 tests)
- GET all subjects, GET by ID, 404
- GET `/obavezni` (> 7 ECTS), GET `/godina/{godina}`, GET `/smer/{smerId}`
- GET `/search` by part of the name
- POST, PUT, PUT 404, DELETE, DELETE 404

**`SmerApiTest`** (10 tests)
- GET all study programmes, GET by ID, 404
- GET `/search`, GET `/departman/{departmanId}`
- POST, PUT, PUT 404, DELETE, DELETE 404

**`DepartmanApiTest`** (8 tests)
- GET all departments, GET by ID, 404
- POST, PUT, PUT 404, DELETE, DELETE 404

## 🔍 Manual QA checklist (frontend + integration)

Start the backend (`mvn spring-boot:run`) and the frontend (`python -m http.server 5500`), then check:

### Smoke test
- [ ] The backend responds at `http://localhost:8080/api/studenti` (JSON with 6 students)
- [ ] The frontend opens at `http://localhost:5500` with no console errors (F12)
- [ ] The H2 console is available at `http://localhost:8080/h2-console`

### Students
- [ ] The table lists all 6 students with their study programme and average grade
- [ ] Adding a student through the modal (required fields: name, age, study programme)
- [ ] Editing an existing student - the table refreshes with the new data
- [ ] Deleting a student - the row disappears from the table
- [ ] Name search works when typing part of a name
- [ ] The study programme filter shows only students of that programme

### Subjects
- [ ] The table lists all 7 subjects
- [ ] Adding, editing and deleting subjects works
- [ ] The "mandatory" filter shows 4 subjects (> 7 ECTS)
- [ ] Subject name search works

### Study programmes and statistics
- [ ] Study programmes are shown with the number of students and subjects
- [ ] Adding and deleting study programmes works
- [ ] Statistics show the total number of students, subjects and study programmes
- [ ] The best student and the list of freshmen are displayed

### Negative scenarios
- [ ] An empty creation form does not send a request (or shows a message)
- [ ] With the backend stopped, the frontend shows an error instead of a blank page
- [ ] Refreshing the page does not break the view (data is loaded from the API again)

## ⚠️ Limitations / known issues

- The backend has no authentication or authorisation - anyone can change data
- There is no server-side input validation (e.g. a negative age or a grade outside 1-10 is accepted)
- The H2 database is in-memory - data is lost when the application restarts
- The frontend is not covered by automated tests (manual checklist only)
