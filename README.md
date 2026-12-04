# 🎓 Univerzitet - Sistem za upravljanje

Kompletan web sistem za upravljanje univerzitetom sa Spring Boot backendom i modernim HTML/CSS/JavaScript frontendom.

## 📋 Pregled projekta

Ova aplikacija omogućava upravljanje studentima, predmetima, smerovima i departmanima univerziteta sa punom CRUD funkcionalnosti, pretragom, filtiranjem i statistikom.

## 🏗️ Arhitektura

```
univerzitet-project/
├── univerzitet-backend/     # Spring Boot REST API
│   ├── src/
│   │   └── main/
│   │       ├── java/com/univerzitet/
│   │       │   ├── config/
│   │       │   ├── controller/
│   │       │   ├── model/
│   │       │   └── repository/
│   │       └── resources/
│   ├── pom.xml
│   ├── src/test/java/com/univerzitet/   # JUnit + MockMvc testovi
│   ├── pom.xml
│   └── README.md
│
└── univerzitet-frontend/    # HTML/CSS/JavaScript
    ├── index.html
    ├── styles.css
    ├── script.js
    └── README.md
```

## ✨ Funkcionalnosti

### Studenti
- ✅ Prikaz svih studenata sa ocenama i prosekom
- ✅ Dodavanje novih studenata
- ✅ Izmena postojećih studenata
- ✅ Brisanje studenata
- ✅ Pretraga studenata po imenu
- ✅ Filtriranje studenata po smeru

### Predmeti
- ✅ Prikaz svih predmeta
- ✅ Dodavanje novih predmeta
- ✅ Izmena postojećih predmeta
- ✅ Brisanje predmeta
- ✅ Pretraga predmeta po nazivu
- ✅ Filtriranje (obavezni predmeti, po godini studija)

### Smerovi
- ✅ Prikaz svih smerova sa statistikom
- ✅ Dodavanje novih smerova
- ✅ Brisanje smerova

### Statistika
- ✅ Ukupan broj studenata, predmeta i smerova
- ✅ Prosečna ocena svih studenata
- ✅ Najbolji student (najveći prosek)
- ✅ Lista brucoša (studenti sa 19 godina)
- ✅ Obavezni predmeti (>7 ESPB poena)

## 🚀 Brzo pokretanje

### 1. Pokreni Backend

```bash
cd univerzitet-backend
mvn clean install
mvn spring-boot:run
```

Backend će biti pokrenut na: **http://localhost:8080**

### 2. Pokreni Frontend

**Opcija A: Live Server (preporučeno)**
- Otvori `univerzitet-frontend` folder u VS Code
- Desni klik na `index.html` → "Open with Live Server"
- Automatski se otvara na http://localhost:5500

**Opcija B: Python HTTP Server**
```bash
cd univerzitet-frontend
python -m http.server 5500
```

**Opcija C: Direktno u browser-u**
- Jednostavno otvori `univerzitet-frontend/index.html` u browser-u

## 📡 API Dokumentacija

Backend pruža REST API sa sledećim endpoint-ima:

### Studenti
```
GET    /api/studenti              - Svi studenti
GET    /api/studenti/{id}         - Student po ID-u
POST   /api/studenti              - Dodaj studenta
PUT    /api/studenti/{id}         - Izmeni studenta
DELETE /api/studenti/{id}         - Obriši studenta
GET    /api/studenti/brucosi      - Brucoši (19 godina)
GET    /api/studenti/najbolji     - Najbolji student
GET    /api/studenti/search?ime=  - Pretraži studente
```

### Predmeti
```
GET    /api/predmeti              - Svi predmeti
GET    /api/predmeti/{id}         - Predmet po ID-u
POST   /api/predmeti              - Dodaj predmet
PUT    /api/predmeti/{id}         - Izmeni predmet
DELETE /api/predmeti/{id}         - Obriši predmet
GET    /api/predmeti/obavezni     - Obavezni predmeti
GET    /api/predmeti/search?naziv= - Pretraži predmete
```

### Smerovi i Departmani
```
GET    /api/smerovi               - Svi smerovi
POST   /api/smerovi               - Dodaj smer
DELETE /api/smerovi/{id}          - Obriši smer

GET    /api/departmani            - Svi departmani
POST   /api/departmani            - Dodaj departman
```

## 🗄️ Baza podataka

Projekat koristi **H2 In-Memory bazu podataka** sa automatskim učitavanjem test podataka.

**Pristup H2 konzoli:**
- URL: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:univerzitetdb`
- Username: `sa`
- Password: (ostavi prazno)

### Test podaci

**Departmani:**
- PMF - Matematika
- PMF - Biologija
- FON

**Smerovi:**
- Informacione tehnologije (IT)
- Primenjena matematika
- Molekularna biologija

**Studenti:**
1. Marko Marković (IT, 19 god, prosek: 9.0)
2. Jovana Jovanović (Matematika, 20 god, prosek: 9.83)
3. Petar Petrović (IT, 19 god, prosek: 7.17)
4. Ana Anić (Matematika, 21 god, prosek: 9.5)
5. Nikola Nikolić (IT, 20 god, prosek: 8.5)
6. Milica Milić (Biologija, 19 god, prosek: 9.83)

**Predmeti:**
- Matematika 1 (8 ESPB, 1. godina)
- Fizika (6 ESPB, 1. godina)
- Programiranje (9 ESPB, 1. godina)
- Engleski (2 ESPB, 1. godina)
- Baze podataka (8 ESPB, 2. godina)
- Algoritmi (10 ESPB, 2. godina)
- Web programiranje (7 ESPB, 2. godina)

## 🔧 Tehnologije

### Backend
- ☕ Java 17
- 🍃 Spring Boot 3.2.0
- 📊 Spring Data JPA
- 🗄️ H2 Database
- 📦 Maven

### Frontend
- 🌐 HTML5
- 🎨 CSS3 (Flexbox, Grid, Animacije)
- ⚡ Vanilla JavaScript (ES6+)
- 🔄 Fetch API

## 🎨 Frontend Dizajn

- **Moderna paleta boja**: Ljubičasto-plavi gradient
- **Animacije**: Smooth hover efekti i transicije
- **Responsive**: Optimizovano za desktop, tablet i mobilne uređaje
- **Intuitivni UX**: Modali za unos podataka, real-time pretraga
- **Dark on Light**: Čitljiv kontrast sa belom pozadinom kartica

## 📝 Primeri korišćenja

### Dodavanje studenta

**Frontend:**
1. Klikni na "Studenti" tab
2. Klikni "➕ Dodaj studenta"
3. Popuni formu i klikni "Sačuvaj"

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

### Pretraga studenata

**Frontend:**
- Upiši ime u search box u "Studenti" tabu

**API:**
```bash
curl http://localhost:8080/api/studenti/search?ime=Marko
```

### Najbolji student

**Frontend:**
- Otvori "Statistika" tab - automatski prikazuje najboljeg studenta

**API:**
```bash
curl http://localhost:8080/api/studenti/najbolji
```

## 🧪 Testovi

Projekat ima **51 automatizovani test** (JUnit 5 + MockMvc) koji pokrivaju REST API i poslovnu logiku.

```bash
cd univerzitet-backend
mvn test
```

Testovi koriste odvojenu H2 bazu i ne utiču na podatke iz razvojne baze. Detaljan opis pokrivenosti i ručna QA checklista su u **[TESTIRANJE.md](TESTIRANJE.md)**.

## 🐛 Troubleshooting

### Backend ne može da se pokrene
**Problem:** Port 8080 je zauzet  
**Rešenje:** Izmeni port u `application.properties`:
```properties
server.port=8081
```
Takođe izmeni u frontendu (`script.js`):
```javascript
const API_URL = 'http://localhost:8081/api';
```

### Frontend ne prikazuje podatke
**Problem:** CORS greška ili backend nije pokrenut  
**Rešenje:**
1. Proveri da li je backend pokrenut: http://localhost:8080/api/studenti
2. Otvori Developer Console (F12) za detaljne greške
3. Backend već ima omogućen CORS za sve origine

### Java verzija
**Problem:** Nekompatibilna Java verzija  
**Rešenje:** Instaliraj Java 17 ili noviju:
```bash
java -version
```

## 📦 Instalacija zavisnosti

### Backend
```bash
# Maven automatski preuzima zavisnosti
mvn clean install
```

### Frontend
```bash
# Nema zavisnosti - vanilla JavaScript!
# Samo otvori index.html u browser-u
```

## 🔐 Bezbednost

⚠️ **NAPOMENA:** Ova aplikacija je razvijena za edukativne svrhe.

Za produkciju bi trebalo dodati:
- Autentifikaciju i autorizaciju (Spring Security)
- HTTPS
- Validaciju unosa na backendu
- CSRF zaštitu
- Rate limiting
- Logging i monitoring

## 📄 Licenca

Ovaj projekat je napravljen za edukativne svrhe - koristi ga slobodno! 🎓

## 👨‍💻 Autor

Kreirao: Jovan  
Datum: 11. Novembar 2026.

---

**Uživaj u korišćenju sistema! 🚀**

Ako imaš pitanja ili problem, proveri README fajlove u svakom folderu za detaljnije informacije.
