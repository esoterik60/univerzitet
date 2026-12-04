# 🚀 KAKO POKRENUTI APLIKACIJU - Jednostavno uputstvo

## ⚡ NAJBRŽI NAČIN (Preporučeno)

### Korak 1: Instaliraj potrebne alate

**A) Java 17 ili novija**
- Preuzmi sa: https://adoptium.net/temurin/releases/
- Odaberi "JDK 17 (LTS)" za Windows x64
- Instaliraj i restartuj računar

**B) Maven**
- Preuzmi sa: https://maven.apache.org/download.cgi
- Odaberi "Binary zip archive" (npr. apache-maven-3.9.5-bin.zip)
- Raspakuj u C:\Program Files\Maven
- Dodaj u PATH:
  1. Otvori System Properties → Environment Variables
  2. U System Variables nađi "Path" i klikni Edit
  3. Dodaj: `C:\Program Files\Maven\bin`
  4. Restartuj CMD

**C) Python 3**
- Preuzmi sa: https://www.python.org/downloads/
- Tokom instalacije OBAVEZNO čekiraj "Add Python to PATH"

---

## 🎯 METOD 1: Batch skripta (NAJLAKŠE!)

1. Ekstraktuj `univerzitet-kompletan-projekat.zip`
2. Dupli klik na `POKRENI-APLIKACIJU.bat`
3. Skripta će automatski:
   - Proveriti Java, Maven i Python
   - Pokrenuti backend na portu 8080
   - Pokrenuti frontend na portu 5500
   - Otvoriti browser

✅ **Gotovo!** Aplikacija radi na: http://localhost:5500

---

## 🎯 METOD 2: Ručno pokretanje (Ako batch ne radi)

### BACKEND:

**Opcija A: Maven (ako imaš instaliran)**
```cmd
cd univerzitet-backend
mvn clean install
mvn spring-boot:run
```

**Opcija B: IntelliJ IDEA (PREPORUČENO)**
1. Otvori IntelliJ IDEA
2. File → Open → Odaberi folder `univerzitet-backend`
3. Sačekaj da se učitaju zavisnosti (Maven)
4. Desni klik na `UniverzitetApplication.java`
5. Klikni "Run 'UniverzitetApplication'"
6. Backend se pokreće na http://localhost:8080

**Opcija C: Eclipse**
1. File → Import → Maven → Existing Maven Projects
2. Odaberi folder `univerzitet-backend`
3. Desni klik na projekat → Run As → Spring Boot App

**Opcija D: VS Code**
1. Instaliraj ekstenzije:
   - "Extension Pack for Java"
   - "Spring Boot Extension Pack"
2. Otvori folder `univerzitet-backend`
3. Otvori `UniverzitetApplication.java`
4. Klikni "Run" iznad main metode

### FRONTEND:

**Opcija A: Python HTTP Server**
```cmd
cd univerzitet-frontend
python -m http.server 5500
```
Otvori: http://localhost:5500

**Opcija B: VS Code Live Server**
1. Otvori VS Code
2. Instaliraj ekstenziju "Live Server"
3. Otvori folder `univerzitet-frontend`
4. Desni klik na `index.html` → "Open with Live Server"

**Opcija C: Node.js http-server**
```cmd
npm install -g http-server
cd univerzitet-frontend
http-server -p 5500
```

**Opcija D: Direktno u browser-u**
- Jednostavno dupli klik na `index.html`
- (Može da ne radi zbog CORS politike nekih browser-a)

---

## 🎯 METOD 3: Koristi IDE (Bez Maven-a)

Ako Maven ne radi, koristi IDE koji automatski upravlja zavisnostima:

### IntelliJ IDEA (NAJBOLJE)

1. **Preuzmi IntelliJ IDEA Community Edition** (besplatno)
   - https://www.jetbrains.com/idea/download/

2. **Otvori backend projekat:**
   - File → Open → Odaberi `univerzitet-backend` folder
   - IntelliJ će automatski detektovati Maven projekat
   - Klikni "Load Maven Project" kada se pojavi notifikacija
   - Sačekaj da preuzme sve zavisnosti (prvi put traje 2-5 min)

3. **Pokreni aplikaciju:**
   - Pronađi `UniverzitetApplication.java` u folderu `src/main/java/com/univerzitet/`
   - Desni klik → Run 'UniverzitetApplication'
   - Backend radi na http://localhost:8080

4. **Pokreni frontend:**
   - Otvori novi terminal u IntelliJ (Alt+F12)
   - Idi u frontend folder: `cd ../univerzitet-frontend`
   - Pokreni server: `python -m http.server 5500`
   - Otvori: http://localhost:5500

---

## ❌ TROUBLESHOOTING - Česte greške

### ⚠️ Greška: "Java nije instalirana"
**Rešenje:**
1. Instaliraj Java 17: https://adoptium.net/temurin/releases/
2. Proveri instalaciju: `java -version` u CMD
3. Ako ne radi, dodaj Java u PATH

### ⚠️ Greška: "mvn nije prepoznat"
**Rešenje 1 - Koristi IntelliJ IDEA:**
- IntelliJ ima ugrađen Maven, ne treba instalacija

**Rešenje 2 - Instaliraj Maven:**
1. Preuzmi: https://maven.apache.org/download.cgi
2. Raspakuj u `C:\Program Files\Maven`
3. Dodaj u PATH: `C:\Program Files\Maven\bin`
4. Restartuj CMD i proveri: `mvn -version`

### ⚠️ Greška: "Port 8080 je zauzet"
**Rešenje:**
1. Otvori `univerzitet-backend/src/main/resources/application.properties`
2. Promeni port:
   ```properties
   server.port=8081
   ```
3. U frontend-u, promeni u `script.js`:
   ```javascript
   const API_URL = 'http://localhost:8081/api';
   ```

### ⚠️ Greška: "Python nije prepoznat"
**Rešenje:**
1. Instaliraj Python: https://www.python.org/downloads/
2. OBAVEZNO čekiraj "Add Python to PATH" tokom instalacije
3. Restartuj računar
4. Proveri: `python --version`

### ⚠️ Frontend prikazuje prazne tabele
**Rešenje:**
1. Proveri da li backend radi: http://localhost:8080/api/studenti
2. Ako ne radi, backend nije pokrenut
3. Otvori Developer Console u browser-u (F12) i pogledaj greške
4. Proveri da li frontend pokušava da se poveže na pravi port

### ⚠️ CORS greška
**Rešenje:**
- Backend već ima omogućen CORS za sve origine
- Ako se javlja greška, možda frontend nije pokrenut kroz server
- Koristi Python HTTP server ili Live Server, NE direktno otvaranje fajla

---

## 📝 PROVERA DA LI SVE RADI

### Test Backend-a:
```
http://localhost:8080/api/studenti
```
Trebalo bi da vidiš JSON sa studentima.

### Test Frontend-a:
```
http://localhost:5500
```
Trebalo bi da vidiš web stranicu sa tabovima.

### Test H2 Console:
```
http://localhost:8080/h2-console
```
JDBC URL: `jdbc:h2:mem:univerzitetdb`
Username: `sa`
Password: (ostavi prazno)

---

## 🎬 FINALNI CHECKLIST

✅ Java 17 instalirana (`java -version`)  
✅ Maven instaliran (`mvn -version`) ILI koristi IntelliJ  
✅ Python instaliran (`python --version`)  
✅ Backend pokrenut (http://localhost:8080/api/studenti vraća JSON)  
✅ Frontend pokrenut (http://localhost:5500 prikazuje stranicu)  
✅ Podaci se učitavaju (vidiš studente u tabelama)  

---

## 💡 PREPORUKA

**Najlakši način je IntelliJ IDEA:**
1. Preuzmi IntelliJ IDEA Community (besplatno)
2. Otvori `univerzitet-backend` projekat
3. Sačekaj da učita Maven zavisnosti
4. Pokreni `UniverzitetApplication.java`
5. U terminalu: `cd ../univerzitet-frontend && python -m http.server 5500`
6. Otvori: http://localhost:5500

---

## 📞 Dodatna pomoć

Ako ništa ne radi, javi mi:
1. Koja greška se tačno javlja
2. Šta si pokušao
3. Screenshot greške

Srećno! 🚀
