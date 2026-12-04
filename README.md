# 🎓 Aurelia University · Academic Information System

[![Tests](https://github.com/esoterik60/univerzitet/actions/workflows/tests.yml/badge.svg)](https://github.com/esoterik60/univerzitet/actions/workflows/tests.yml)

A university management system with a Spring Boot REST API and an institutional web portal, built as a student project and used as a QA portfolio piece. The interface is branded as **Aurelia University**, a fictional institution.

## 📋 Project overview

The application manages students, courses, study programmes and departments, with full CRUD functionality, search, filtering and faculty statistics.

## 🏗️ Architecture

```
univerzitet/
├── START-HERE.bat                # Quick guide
├── RUNNING-THE-APP.md            # How to start everything
├── TESTING.md                    # Test coverage + manual QA checklist
├── univerzitet-backend/          # Spring Boot REST API
│   ├── src/main/java/com/univerzitet/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── model/
│   │   └── repository/
│   ├── src/test/java/com/univerzitet/   # JUnit + MockMvc tests
│   ├── src/main/resources/application.properties
│   ├── mvnw / mvnw.cmd           # Maven wrapper
│   ├── START-APP.bat
│   └── pom.xml
│
└── univerzitet-frontend/         # HTML/CSS/JavaScript portal
    ├── index.html
    ├── styles.css
    ├── script.js
    ├── START-FRONTEND.bat
    └── README.md
```

## ✨ Features

### Students
- ✅ Student records with grades, GPA and study programme
- ✅ Add new students, edit and delete records
- ✅ Search students by name
- ✅ Filter students by study programme

### Courses
- ✅ Full course catalogue with ECTS credits
- ✅ Add, edit and delete courses
- ✅ Search courses by title
- ✅ Filtering (mandatory courses, by year of study)

### Study programmes
- ✅ Programme cards with department and enrolment figures
- ✅ Add and delete study programmes

### Statistics
- ✅ Total number of students, courses and programmes
- ✅ Average grade across all records
- ✅ Student of the semester (highest GPA)
- ✅ First-year students (age 19)
- ✅ Mandatory courses (more than 7 ECTS)

## 🚀 Quick start

### 1. Start the backend

```bash
cd univerzitet-backend
./mvnw spring-boot:run      # Windows: mvnw.cmd spring-boot:run
```

Or double-click `univerzitet-backend/START-APP.bat`. The backend runs at **http://localhost:8080**.

### 2. Start the frontend

```bash
cd univerzitet-frontend
python -m http.server 5500
```

Or double-click `univerzitet-frontend/START-FRONTEND.bat`. It opens at **http://localhost:5500**.

A step-by-step guide with troubleshooting is in [RUNNING-THE-APP.md](RUNNING-THE-APP.md).

## 📡 API documentation

### Students
```
GET    /api/studenti              - All students
GET    /api/studenti/{id}         - Student by ID
POST   /api/studenti              - Add a student
PUT    /api/studenti/{id}         - Update a student
DELETE /api/studenti/{id}         - Delete a student
GET    /api/studenti/brucosi      - First-year students (age 19)
GET    /api/studenti/najbolji     - Best student by GPA
GET    /api/studenti/search?ime=  - Search students
GET    /api/studenti/smer/{smerId} - Students of one programme
```

### Courses
```
GET    /api/predmeti              - All courses
GET    /api/predmeti/{id}         - Course by ID
POST   /api/predmeti              - Add a course
PUT    /api/predmeti/{id}         - Update a course
DELETE /api/predmeti/{id}         - Delete a course
GET    /api/predmeti/obavezni     - Mandatory courses (> 7 ECTS)
GET    /api/predmeti/search?naziv= - Search courses
GET    /api/predmeti/godina/{godina} - Courses of a study year
```

### Study programmes and departments
```
GET    /api/smerovi               - All study programmes
POST   /api/smerovi               - Add a study programme
DELETE /api/smerovi/{id}          - Delete a study programme

GET    /api/departmani            - All departments
POST   /api/departmani            - Add a department
```

## 🗄️ Database

The project uses an **H2 in-memory database** with automatic seed data.

**H2 console:**
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:univerzitetdb`
- Username: `sa`
- Password: (leave empty)

### Seed data

**Departments:** PMF - Mathematics, PMF - Biology, FON

**Study programmes:** Information Technologies (IT), Applied Mathematics, Molecular Biology

**Students:**
1. Marko Marković (IT, 19, GPA 9.0)
2. Jovana Jovanović (Mathematics, 20, GPA 9.83)
3. Petar Petrović (IT, 19, GPA 7.17)
4. Ana Anić (Mathematics, 21, GPA 9.5)
5. Nikola Nikolić (IT, 20, GPA 8.5)
6. Milica Milić (Biology, 19, GPA 9.83)

**Courses:**
- Matematika 1 (8 ECTS, year 1)
- Fizika (6 ECTS, year 1)
- Programiranje (9 ECTS, year 1)
- Engleski (2 ECTS, year 1)
- Baze podataka (8 ECTS, year 2)
- Algoritmi (10 ECTS, year 2)
- Web programiranje (7 ECTS, year 2)

## 🔧 Technologies

### Backend
- ☕ Java 17
- 🍃 Spring Boot 3.2.0
- 📊 Spring Data JPA
- 🗄️ H2 Database
- 📦 Maven (wrapper included)

### Frontend
- 🌐 HTML5
- 🎨 CSS3 (custom properties, Flexbox, Grid)
- ⚡ Vanilla JavaScript (ES6+)
- 🔄 Fetch API

## 🎨 Interface

The portal follows an academic institutional style rather than a generic dashboard:

- **Palette**: deep navy (`#0d2743`), brass gold (`#c2a253`) and warm paper (`#fbf9f4`)
- **Masthead**: university crest, wordmark, academic year and a dark navigation bar
- **Content**: bordered panels, uppercase table headers, programme tags, GPA pills and status badges
- **Feedback**: toast notifications, offline banner when the API is unavailable
- **Responsive**: desktop, tablet and mobile layouts

## 📝 Usage examples

### Adding a student

**Frontend:** Students → "+ New student" → fill the form → "Save student"

**API:**
```bash
curl -X POST http://localhost:8080/api/studenti \
  -H "Content-Type: application/json" \
  -d '{
    "ime": "Milan Milanović",
    "brojGodina": 20,
    "ocene": [9.0, 8.5, 10.0],
    "smer": {"id": 1}
  }'
```

### Searching students

```bash
curl http://localhost:8080/api/studenti/search?ime=Marko
```

### Best student

```bash
curl http://localhost:8080/api/studenti/najbolji
```

## 🧪 Tests

The project has **51 automated tests** (JUnit 5 + MockMvc) covering the REST API and the business logic. They run on every push through GitHub Actions (badge at the top of this file).

```bash
cd univerzitet-backend
mvn test
```

The tests use a separate H2 database and do not affect development data. A detailed coverage description and a manual QA checklist are in **[TESTING.md](TESTING.md)**.

## 🐛 Troubleshooting

### The backend won't start
**Problem:** Port 8080 is already in use  
**Solution:** Change the port in `application.properties`:
```properties
server.port=8081
```
Also change it in the frontend (`script.js`):
```javascript
const API_URL = 'http://localhost:8081/api';
```

### The frontend shows no data
**Problem:** CORS error or the backend is not running  
**Solution:**
1. Check that the backend is running: http://localhost:8080/api/studenti
2. Open the Developer Console (F12) for detailed errors
3. The backend already enables CORS for all origins

### Java version
**Problem:** Incompatible Java version  
**Solution:** Install Java 17 or newer:
```bash
java -version
```

## 📦 Dependencies

### Backend
```bash
# The Maven wrapper downloads everything on first run
./mvnw clean install
```

### Frontend
```bash
# No dependencies - vanilla JavaScript
```

## 🔐 Security

⚠️ **NOTE:** This application was built for educational purposes.

For production you would need to add:
- Authentication and authorisation (Spring Security)
- HTTPS
- Input validation on the backend
- CSRF protection
- Rate limiting
- Logging and monitoring

## 📄 License

This project was built for educational purposes - feel free to use it! 🎓

## 👨‍💻 Author

Created by: Jovan
