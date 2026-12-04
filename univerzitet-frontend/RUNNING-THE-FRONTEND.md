# 🚀 Running the frontend

The frontend is a static page (`index.html`, `styles.css`, `script.js`) that talks to the backend REST API at `http://localhost:8080/api`.

## Prerequisite

The backend must be running. See `../univerzitet-backend/RUNNING-THE-APP.md`.

## Option 1: Start script (easiest)

Double-click `START-FRONTEND.bat`. It checks for Python, warns you if the backend is not reachable, opens the browser and serves the page on port 5500.

## Option 2: Python

```cmd
cd univerzitet-frontend
python -m http.server 5500
```

Open http://localhost:5500

## Option 3: VS Code Live Server

1. Install the "Live Server" extension
2. Open the `univerzitet-frontend` folder
3. Right-click `index.html` → "Open with Live Server"

## Option 4: Node.js

```cmd
npm install -g http-server
cd univerzitet-frontend
http-server -p 5500
```

## Option 5: Open the file directly

Double-click `index.html`. Some browsers block requests from `file://` pages, so a local server is recommended.

## Changing the API address

The API base URL is defined at the top of `script.js`:

```javascript
const API_URL = 'http://localhost:8080/api';
```

If the backend runs on another port, change it there and restart the frontend.

## What you should see

- Masthead with the university crest, academic year and navigation (Students, Courses, Programmes, Statistics)
- Six seeded students in the table with their programme, grades and GPA
- Seven courses in the catalogue
- Three study programmes as cards
- Statistics with enrolment totals, the student of the semester, first-year students and mandatory courses

## Troubleshooting

**Red banner: "The registry service is unreachable"**
- The backend is not running, or it runs on a different port
- Check http://localhost:8080/api/studenti in the browser
- Check the Developer Console (F12)

**CORS error**
- The backend already allows all origins; make sure you are not opening the page through a proxy

**Empty tables**
- Open the Network tab and check the API responses
