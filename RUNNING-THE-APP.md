# 🚀 Running the application

A short guide to starting the whole system: Spring Boot backend on port 8080 and the web frontend on port 5500.

## ✅ What you need

| Tool | Version | Notes |
|------|---------|-------|
| Java | 17 or newer | https://adoptium.net/temurin/releases/ |
| Maven | any recent | optional - the project includes a wrapper |
| Python 3 | 3.x | optional - only to serve the frontend locally |

## ⚡ Quick start

### 1. Start the backend

Double-click `univerzitet-backend\START-APP.bat`, or from a terminal:

```cmd
cd univerzitet-backend
mvnw.cmd spring-boot:run
```

The backend starts on **http://localhost:8080**.

### 2. Start the frontend

Double-click `univerzitet-frontend\START-FRONTEND.bat`, or:

```cmd
cd univerzitet-frontend
python -m http.server 5500
```

Open **http://localhost:5500**.

You should see the academic portal with six students, seven courses and three study programmes.

## 🎯 Running without the scripts

**Backend** (see `univerzitet-backend/RUNNING-THE-APP.md` for all options):

```cmd
cd univerzitet-backend
mvnw.cmd spring-boot:run
```

**Frontend** (see `univerzitet-frontend/RUNNING-THE-FRONTEND.md`):

```cmd
cd univerzitet-frontend
python -m http.server 5500
```

## 🧪 Running the automated tests

```cmd
cd univerzitet-backend
mvnw.cmd test
```

51 tests should pass. The GitHub Actions workflow runs the same command on every push.

## ❌ Troubleshooting

### "java is not recognized"
Install Java 17+ and add it to `PATH`, then reopen the terminal.

### "mvnw.cmd is not recognized"
Run the command from the `univerzitet-backend` folder.

### Port 8080 is already in use
Change `server.port` in `univerzitet-backend/src/main/resources/application.properties` and update `API_URL` in `univerzitet-frontend/script.js`.

### The page shows "The registry service is unreachable"
The backend is not running or runs on a different port. Check http://localhost:8080/api/studenti.

### Port 5500 is already in use
Serve the frontend on another port (`python -m http.server 5501`) - the API address does not change.

### CORS error
The backend allows all origins by default; make sure XHR requests target `http://localhost:8080/api`.

## ✔️ Final checklist

- [ ] `java -version` shows 17 or newer
- [ ] Backend answers on http://localhost:8080/api/studenti
- [ ] Frontend opens on http://localhost:5500
- [ ] Students, courses and programmes are visible in the tables
- [ ] H2 console opens on http://localhost:8080/h2-console
- [ ] `mvnw.cmd test` passes
