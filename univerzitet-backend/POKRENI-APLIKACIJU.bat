@echo off
chcp 65001 >nul
echo ╔════════════════════════════════════════════════════════════╗
echo ║   🎓 UNIVERZITET - POKRETANJE APLIKACIJE                  ║
echo ╚════════════════════════════════════════════════════════════╝
echo.

REM Provera Java verzije
echo [1/5] 🔍 Provera Java verzije...
java -version 2>nul
if errorlevel 1 (
    echo ❌ GREŠKA: Java nije instalirana!
    echo.
    echo 📥 Preuzmi Java 17 sa:
    echo    https://adoptium.net/temurin/releases/
    echo.
    pause
    exit /b 1
)
echo ✅ Java je pronađena!
echo.

REM Provera Maven
echo [2/5] 🔍 Provera Maven...
mvn -version >nul 2>&1
if errorlevel 1 (
    echo ⚠️  Maven nije instaliran - koristim alternativno pokretanje
    set USE_GRADLE=1
) else (
    echo ✅ Maven je pronađen!
    set USE_GRADLE=0
)
echo.

REM Provera Python
echo [3/5] 🔍 Provera Python...
python --version >nul 2>&1
if errorlevel 1 (
    echo ❌ Python nije instaliran!
    echo 📥 Preuzmi Python sa: https://www.python.org/downloads/
    pause
    exit /b 1
)
echo ✅ Python je pronađen!
echo.

echo [4/5] 🚀 Pokretanje Backend-a...
echo.
echo Backend će se pokrenuti na: http://localhost:8080
echo.

REM Kompiluj i pokreni backend
cd univerzitet-backend

if %USE_GRADLE%==0 (
    echo Koristim Maven...
    start "Backend Server" cmd /k "mvn spring-boot:run"
) else (
    echo Koristim direktnu Java kompilaciju...
    echo NAPOMENA: Potrebno je ručno kompajlirati projekat u IDE-u
    echo Otvori projekat u IntelliJ IDEA ili Eclipse i pokreni UniverzitetApplication.java
    pause
)

cd ..
timeout /t 5 >nul

echo.
echo [5/5] 🌐 Pokretanje Frontend-a...
echo.
echo Frontend će se pokrenuti na: http://localhost:5500
echo.

cd univerzitet-frontend
start "Frontend Server" cmd /k "python -m http.server 5500"

timeout /t 3 >nul

echo.
echo ╔════════════════════════════════════════════════════════════╗
echo ║   ✅ APLIKACIJA JE POKRENUTA!                             ║
echo ╚════════════════════════════════════════════════════════════╝
echo.
echo 🌐 Backend:  http://localhost:8080
echo 🌐 Frontend: http://localhost:5500
echo 🗄️  H2 Console: http://localhost:8080/h2-console
echo.
echo 📝 Za zaustavljanje, zatvori oba CMD prozora
echo.
echo 🌟 Otvori browser i idi na: http://localhost:5500
echo.
pause
