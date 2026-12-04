# 🌐 Univerzitet Frontend - HTML/CSS/JavaScript

Moderan web interfejs za sistem upravljanja univerzitetom.

## ✨ Funkcionalnosti

✅ **Studenti**
- Prikaz svih studenata sa ocenama i prosekom
- Dodavanje/izmena/brisanje studenata
- Pretraga po imenu
- Filtriranje po smeru

✅ **Predmeti**
- Prikaz svih predmeta
- Dodavanje/izmena/brisanje predmeta
- Pretraga po nazivu
- Filtriranje (obavezni, po godini)

✅ **Smerovi**
- Prikaz smerova sa statistikom
- Dodavanje/brisanje smerova

✅ **Statistika**
- Ukupan broj studenata/predmeta/smerova
- Prosečna ocena
- Najbolji student
- Brucoši (19 godina)
- Obavezni predmeti

## 🚀 Pokretanje

### Način 1: Live Server (preporučeno)

1. Instaliraj Visual Studio Code
2. Instaliraj ekstenziju "Live Server"
3. Desni klik na `index.html` → "Open with Live Server"
4. Automatski će se otvoriti na http://localhost:5500

### Način 2: Python HTTP Server

```bash
python -m http.server 5500
```
Otvori: http://localhost:5500

### Način 3: Node.js HTTP Server

```bash
npm install -g http-server
http-server -p 5500
```
Otvori: http://localhost:5500

### Način 4: Direktno u browser-u

Jednostavno otvori `index.html` u browser-u.

## ⚠️ Važno

**Backend mora biti pokrenut na http://localhost:8080 pre otvaranja frontend-a!**

Ako backend radi na drugom portu, izmeni u `script.js`:
```javascript
const API_URL = 'http://localhost:8080/api';
```

## 🎨 Dizajn

- Moderan gradient dizajn (ljubičasto-plavo)
- Animacije i hover efekti
- Responsive layout (mobile-friendly)
- Intuitivni modali za unos podataka
- Real-time pretraga i filtriranje

## 📁 Fajlovi

- `index.html` - Glavna stranica sa svim tabovima
- `styles.css` - Svi stilovi i animacije
- `script.js` - Sva JavaScript funkcionalnost

## 🔧 Tehnologije

- HTML5
- CSS3 (Flexbox, Grid, Animacije)
- Vanilla JavaScript (ES6+)
- Fetch API za REST komunikaciju

## 📱 Responsive

Aplikacija je optimizovana za:
- Desktop (1400px+)
- Tablet (768px - 1400px)
- Mobilni (< 768px)

## 🐛 Troubleshooting

**Problem: "Greška pri učitavanju studenata"**
- Proveri da li je backend pokrenut
- Proveri da li backend radi na http://localhost:8080
- Otvori Developer Console (F12) za detaljne greške

**Problem: CORS greška**
- Backend ima omogućen CORS za sve origine
- Ako koristiš drugačiju konfiguraciju, izmeni u backendu

**Problem: Prazne tabele**
- Proveri Network tab u Developer Tools
- Proveri da li API vraća podatke (http://localhost:8080/api/studenti)
