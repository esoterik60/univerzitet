# 🌐 University Frontend - HTML/CSS/JavaScript

Institutional web interface for the university management system, styled as an academic registry portal.

## ✨ Features

✅ **Students**
- Student records with grades, GPA and study programme
- Add / edit / delete students
- Search by name
- Filter by study programme

✅ **Courses**
- Full course catalogue with ECTS credits
- Add / edit / delete courses
- Search by title
- Filtering (mandatory courses, by year of study)

✅ **Study programmes**
- Programme cards with department and enrolment figures
- Add / delete programmes

✅ **Statistics**
- Total number of students, courses and programmes
- Average grade across all records
- Student of the semester (highest GPA)
- First-year students (age 19)
- Mandatory courses (more than 7 ECTS)

## 🚀 Running the frontend

### Option 1: Live Server (recommended)

1. Install Visual Studio Code
2. Install the "Live Server" extension
3. Right-click `index.html` → "Open with Live Server"
4. It opens automatically at http://localhost:5500

### Option 2: Python HTTP server

```bash
python -m http.server 5500
```
Open: http://localhost:5500

### Option 3: Node.js HTTP server

```bash
npm install -g http-server
http-server -p 5500
```

### Option 4: Start script

Double-click `START-FRONTEND.bat`.

## ⚠️ Important

**The backend must be running on http://localhost:8080 before you open the frontend.**

If the backend runs on a different port, change it in `script.js`:

```javascript
const API_URL = 'http://localhost:8080/api';
```

When the backend is unreachable, the page shows a red banner instead of failing silently.

## 🎨 Design

The interface follows an academic institutional style rather than a generic dashboard:

- **Palette**: deep navy (`#0d2743`), brass gold (`#c2a253`) and warm paper (`#fbf9f4`)
- **Typography**: serif headings (Georgia) with a clean sans-serif interface
- **Masthead**: university crest, wordmark and academic year, with a dark navigation bar
- **Content**: bordered panels, uppercase table headers, status badges and GPA pills
- **Programme cards**: department, student count and course count
- **Feedback**: toast notifications instead of browser alerts, offline banner when the API is down
- **Responsive**: desktop, tablet and mobile layouts

## 📁 Files

- `index.html` - Single page with all sections and modals
- `styles.css` - Design tokens, layout and components
- `script.js` - Data loading, rendering, forms and notifications

## 🔧 Technologies

- HTML5
- CSS3 (custom properties, Flexbox, Grid, transitions)
- Vanilla JavaScript (ES6+)
- Fetch API for REST communication

## 📱 Responsive

Optimised for:
- Desktop (1280px+)
- Tablet (680px - 1280px)
- Mobile (< 680px)

## 🐛 Troubleshooting

**Problem: "The registry service is unreachable" banner**
- Check that the backend is running at http://localhost:8080/api/studenti
- Open the Developer Console (F12) for details

**Problem: CORS error**
- The backend already enables CORS for all origins

**Problem: Empty tables**
- Check the Network tab in Developer Tools
- Check that the API returns data (http://localhost:8080/api/studenti)
