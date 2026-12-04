# 🎓 Univerzitet Backend - Spring Boot REST API

Backend aplikacija za sistem upravljanja univerzitetom.

## 📋 Sadržaj

- Spring Boot 3.2.0
- Spring Data JPA
- H2 In-Memory baza podataka
- REST API sa CORS podrškom

## 🚀 Pokretanje

### Preduslov
- Java 17 ili novija verzija
- Maven

### Koraci:

```bash
# Kompiluj projekat
mvn clean install

# Pokreni aplikaciju
mvn spring-boot:run
```

Backend će biti dostupan na: **http://localhost:8080**

## 📡 API Endpoints

### Studenti
- `GET /api/studenti` - Svi studenti
- `GET /api/studenti/{id}` - Student po ID-u
- `POST /api/studenti` - Dodaj studenta
- `PUT /api/studenti/{id}` - Izmeni studenta
- `DELETE /api/studenti/{id}` - Obriši studenta
- `GET /api/studenti/brucosi` - Brucoši (19 godina)
- `GET /api/studenti/najbolji` - Najbolji student
- `GET /api/studenti/search?ime={ime}` - Pretraži

### Predmeti
- `GET /api/predmeti` - Svi predmeti
- `GET /api/predmeti/{id}` - Predmet po ID-u
- `POST /api/predmeti` - Dodaj predmet
- `PUT /api/predmeti/{id}` - Izmeni predmet
- `DELETE /api/predmeti/{id}` - Obriši predmet
- `GET /api/predmeti/obavezni` - Obavezni predmeti (>7 ESPB)
- `GET /api/predmeti/search?naziv={naziv}` - Pretraži

### Smerovi
- `GET /api/smerovi` - Svi smerovi
- `POST /api/smerovi` - Dodaj smer
- `DELETE /api/smerovi/{id}` - Obriši smer

### Departmani
- `GET /api/departmani` - Svi departmani
- `POST /api/departmani` - Dodaj departman

## 🗄️ H2 Console

Pristup bazi podataka:
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:univerzitetdb`
- Username: `sa`
- Password: (ostavi prazno)

## 📊 Test podaci

Aplikacija automatski učitava test podatke pri pokretanju:
- 3 departmana (PMF - Matematika, PMF - Biologija, FON)
- 3 smera (IT, Primenjena matematika, Molekularna biologija)
- 6 studenata
- 7 predmeta

## 📁 Struktura

```
src/
├── main/
│   ├── java/com/univerzitet/
│   │   ├── UniverzitetApplication.java
│   │   ├── config/
│   │   │   └── DataLoader.java
│   │   ├── controller/
│   │   │   ├── DepartmanController.java
│   │   │   ├── PredmetController.java
│   │   │   ├── SmerController.java
│   │   │   └── StudentController.java
│   │   ├── model/
│   │   │   ├── Departman.java
│   │   │   ├── Predmet.java
│   │   │   ├── Smer.java
│   │   │   └── Student.java
│   │   └── repository/
│   │       ├── DepartmanRepository.java
│   │       ├── PredmetRepository.java
│   │       ├── SmerRepository.java
│   │       └── StudentRepository.java
│   └── resources/
│       └── application.properties
└── pom.xml
```

## ⚙️ Konfiguracija

Izmeni `src/main/resources/application.properties` za dodatne postavke:
- Port: `server.port=8080`
- Baza podataka: `spring.datasource.url`
- CORS: `spring.web.cors.allowed-origins`
