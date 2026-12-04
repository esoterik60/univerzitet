# 🎓 Univerzitet - University Management System

[![Tests](https://github.com/esoterik60/univerzitet/actions/workflows/tests.yml/badge.svg)](https://github.com/esoterik60/univerzitet/actions/workflows/tests.yml)

A complete web system for managing a university, with a Spring Boot backend and a modern HTML/CSS/JavaScript frontend.

## 📋 Project overview

The application supports managing students, subjects, study programmes and departments, with full CRUD functionality, search, filtering and statistics.

## 🏗️ Architecture

```
univerzitet/
├── univerzitet-backend/     # Spring Boot REST API
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/univerzitet/
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── model/
│   │   │   │   └── repository/
│   │   │   └── resources/
│   │   └── test/java/com/univerzitet/   # JUnit + MockMvc tests
│   ├── pom.xml
│   └── README.md
│
└── univerzitet-frontend/    # HTML/CSS/JavaScript
    ├── index.html
    ├── styles.css
    ├── script.js
    └── README.md
```

## ✨ Features

### Students
- ✅ List all students with grades and average grade
- ✅ Add new students
- ✅ Edit existing students
- ✅ Delete students
- ✅ Search students by name
- ✅ Filter students by study programme

### Subjects
- ✅ List all subjects
- ✅ Add new subjects
- ✅ Edit existing subjects
- ✅ Delete subjects
- ✅ Search subjects by name
- ✅ Filtering (mandatory subjects, by year of study)

### Study programmes
- ✅ List all study programmes with statistics
- ✅ Add new study programmes
- ✅ Delete study programmes

### Statistics
- ✅ Total number of students, subjects and study programmes
- ✅ Average grade of all students
- ✅ Best student (highest average grade)
- ✅ List of freshmen (students aged 19)
- ✅ Mandatory subjects (more than 7 ECTS credits)

## 🚀 Quick start

### 1. Start the backend

```bash
cd univerzitet-backend
mvn clean install
mvn spring-boot:run
```

The backend runs at: **http://localhost:8080**

### 2. Start the frontend

**Option A: Live Server (recommended)**
- Open the `univerzitet-frontend` folder in VS Code
- Right-click `index.html` → "Open with Live Server"
- It opens automatically at http://localhost:5500

**Option B: Python HTTP server**
```bash
cd univerzitet-frontend
python -m http.server 5500
```

**Option C: Open directly in the browser**
- Simply open `univerzitet-frontend/index.html` in a browser

## 📡 API documentation

The backend exposes a REST API with the following endpoints:

### Students
```
GET    /api/studenti              - All students
GET    /api/studenti/{id}         - Student by ID
POST   /api/studenti              - Add a student
PUT    /api/studenti/{id}         - Update a student
DELETE /api/studenti/{id}         - Delete a student
GET    /api/studenti/brucosi      - Freshmen (students aged 19)
GET    /api/studenti/najbolji     - Best student
GET    /api/studenti/search?ime=  - Search students
```

### Subjects
```
GET    /api/predmeti              - All subjects
GET    /api/predmeti/{id}         - Subject by ID
POST   /api/predmeti              - Add a subject
PUT    /api/predmeti/{id}         - Update a subject
DELETE /api/predmeti/{id}         - Delete a subject
GET    /api/predmeti/obavezni     - Mandatory subjects
GET    /api/predmeti/search?naziv= - Search subjects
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

The project uses an **H2 in-memory database** with automatic test data loading.

**Accessing the H2 console:**
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:univerzitetdb`
- Username: `sa`
- Password: (leave empty)

### Test data

**Departments:**
- PMF - Mathematics
- PMF - Biology
- FON

**Study programmes:**
- Information Technologies (IT)
- Applied Mathematics
- Molecular Biology

**Students:**
1. Marko Marković (IT, 19 years, average: 9.0)
2. Jovana Jovanović (Mathematics, 20 years, average: 9.83)
3. Petar Petrović (IT, 19 years, average: 7.17)
4. Ana Anić (Mathematics, 21 years, average: 9.5)
5. Nikola Nikolić (IT, 20 years, average: 8.5)
6. Milica Milić (Biology, 19 years, average: 9.83)

**Subjects:**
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
- 📦 Maven

### Frontend
- 🌐 HTML5
- 🎨 CSS3 (Flexbox, Grid, animations)
- ⚡ Vanilla JavaScript (ES6+)
- 🔄 Fetch API

## 🎨 Frontend design

- **Modern colour palette**: purple-blue gradient
- **Animations**: smooth hover effects and transitions
- **Responsive**: optimised for desktop, tablet and mobile devices
- **Intuitive UX**: modals for data entry, real-time search
- **Dark on light**: readable contrast with white card backgrounds

## 📝 Usage examples

### Adding a student

**Frontend:**
1. Click the "Studenti" tab
2. Click "➕ Dodaj studenta"
3. Fill in the form and click "Sačuvaj"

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

**Frontend:**
- Type a name into the search box in the "Studenti" tab

**API:**
```bash
curl http://localhost:8080/api/studenti/search?ime=Marko
```

### Best student

**Frontend:**
- Open the "Statistika" tab - it automatically shows the best student

**API:**
```bash
curl http://localhost:8080/api/studenti/najbolji
```

## 🧪 Tests

The project has **51 automated tests** (JUnit 5 + MockMvc) covering the REST API and the business logic. They run on every push through GitHub Actions (see the badge at the top of this file).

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

## 📦 Dependency installation

### Backend
```bash
# Maven downloads dependencies automatically
mvn clean install
```

### Frontend
```bash
# No dependencies - vanilla JavaScript!
# Just open index.html in a browser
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
Date: 11 November 2026

---

**Enjoy using the system! 🚀**

If you have questions or run into problems, check the README files in each folder for more details.
