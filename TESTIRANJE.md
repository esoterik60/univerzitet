# 🧪 TESTIRANJE - Univerzitet projekat

Projekat sadrži automatizovane testove za backend REST API i ručnu QA checklistu za frontend.

## 📊 Pregled testova

| Vrsta | Broj testova | Alat |
|-------|--------------|------|
| Unit testovi (model) | 7 | JUnit 5 |
| Integracioni testovi (REST API) | 44 | Spring Boot Test + MockMvc |
| **Ukupno** | **51** | |

## 🚀 Pokretanje testova

```bash
cd univerzitet-backend
mvn test
```

Rezultat se ispisuje u konzoli, a detaljni izveštaji su u `target/surefire-reports/`.

Pokretanje samo jedne klase:

```bash
mvn test -Dtest=StudentApiTest
```

> Testovi koriste odvojenu H2 bazu (`univerzitetdb-test`) i ne diraju podatke iz razvojne baze.
> Svaki test koji menja podatke radi u transakciji koja se poništava, pa se testovi ne zagađuju međusobno.

## ✅ Šta je pokriveno

### Unit testovi - `src/test/java/com/univerzitet/model/`

**`StudentTest`** (4 testa)
- Prosek se računa kao aritmetička sredina ocena
- Prosek je 0 kada student nema ocena
- Prosek je 0 kada je lista ocena `null`
- Prosek sa jednom ocenom

**`PredmetTest`** (3 testa)
- Predmet sa više od 7 ESPB je obavezan
- Granična vrednost: predmet sa tačno 7 ESPB nije obavezan
- Predmet sa manje od 7 ESPB nije obavezan

### Integracioni testovi - `src/test/java/com/univerzitet/api/`

**`StudentApiTest`** (14 testova)
- GET svi studenti, GET po ID-u, 404 za nepostojeći ID
- POST kreiranje, PUT izmena, PUT 404, DELETE, DELETE 404
- GET `/brucosi` (samo studenti sa 19 godina)
- GET `/najbolji` (student sa najvećim prosekom)
- GET `/search` (pronalaženje, nezavisnost od velikih/malih slova, prazna lista)
- GET `/smer/{smerId}` (filtriranje po smeru)

**`PredmetApiTest`** (12 testova)
- GET svi predmeti, GET po ID-u, 404
- GET `/obavezni` (> 7 ESPB), GET `/godina/{godina}`, GET `/smer/{smerId}`
- GET `/search` po delu naziva
- POST, PUT, PUT 404, DELETE, DELETE 404

**`SmerApiTest`** (10 testova)
- GET svi smerovi, GET po ID-u, 404
- GET `/search`, GET `/departman/{departmanId}`
- POST, PUT, PUT 404, DELETE, DELETE 404

**`DepartmanApiTest`** (8 testova)
- GET svi departmani, GET po ID-u, 404
- POST, PUT, PUT 404, DELETE, DELETE 404

## 🔍 Ručna QA checklista (frontend + integracija)

Pokreni backend (`mvn spring-boot:run`) i frontend (`python -m http.server 5500`), pa proveri:

### Smoke test
- [ ] Backend odgovara na `http://localhost:8080/api/studenti` (JSON sa 6 studenata)
- [ ] Frontend se otvara na `http://localhost:5500` bez greške u konzoli (F12)
- [ ] H2 konzola dostupna na `http://localhost:8080/h2-console`

### Studenti
- [ ] Tabela prikazuje svih 6 studenata sa smerom i prosekom
- [ ] Dodavanje studenta kroz modal (obavezna polja: ime, godine, smer)
- [ ] Izmena postojećeg studenta - podaci se osvežavaju u tabeli
- [ ] Brisanje studenta - red nestaje iz tabele
- [ ] Pretraga po imenu radi unosom dela imena
- [ ] Filter po smeru prikazuje samo studente tog smera

### Predmeti
- [ ] Tabela prikazuje svih 7 predmeta
- [ ] Dodavanje, izmena i brisanje predmeta rade
- [ ] Filter "obavezni" prikazuje 4 predmeta (> 7 ESPB)
- [ ] Pretraga po nazivu predmeta radi

### Smerovi i statistika
- [ ] Smerovi se prikazuju sa brojem studenata i predmeta
- [ ] Dodavanje i brisanje smera rade
- [ ] Statistika prikazuje ukupan broj studenata, predmeta i smerova
- [ ] Prikazani su najbolji student i lista brucoša

### Negativni scenariji
- [ ] Prazna forma za dodavanje ne šalje zahtev (ili prikazuje poruku)
- [ ] Prekid rada backenda - frontend prikazuje grešku umesto prazne stranice
- [ ] Osvežavanje stranice ne ruši prikaz (podaci se ponovo učitavaju sa API-ja)

## ⚠️ Ograničenja / poznati nedostaci

- Backend nema autentifikaciju ni autorizaciju - svako može da menja podatke
- Nema serverske validacije unosa (npr. negativan broj godina ili ocena van 1-10 se prihvata)
- H2 baza je in-memory - podaci se gube pri restartu aplikacije
- Frontend nije pokriven automatizovanim testovima (samo ručna checklista)
