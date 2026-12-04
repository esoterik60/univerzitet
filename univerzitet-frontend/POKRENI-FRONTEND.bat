@echo off
chcp 65001 >nul
echo ╔════════════════════════════════════════════════════════════╗
echo ║   🌐 UNIVERZITET - POKRETANJE FRONTEND-a                  ║
echo ╚════════════════════════════════════════════════════════════╝
echo.

REM Provera Python
echo [1/2] 🔍 Provera Python...
python --version >nul 2>&1
if errorlevel 1 (
    echo ❌ Python nije instaliran!
    echo.
    echo 📥 Preuzmi Python sa: https://www.python.org/downloads/
    echo    Obavezno čekiraj "Add Python to PATH" tokom instalacije!
    echo.
    pause
    exit /b 1
)
echo ✅ Python je pronađen!
echo.

REM Provera da li backend radi
echo [2/2] 🔍 Provera da li backend radi...
curl -s http://localhost:8080/api/studenti >nul 2>&1
if errorlevel 1 (
    echo ⚠️  UPOZORENJE: Backend ne radi na http://localhost:8080
    echo.
    echo    Prvo pokreni backend pre frontend-a!
    echo    Otvori IntelliJ IDEA i pokreni UniverzitetApplication.java
    echo.
    echo Pritisnite bilo koji taster da nastavite sa pokretanjem frontend-a...
    pause >nul
)
echo.

echo 🚀 Pokretanje Frontend servera...
echo.
echo Frontend će biti dostupan na: http://localhost:5500
echo.
echo Otvori browser i idi na: http://localhost:5500
echo.
echo Za zaustavljanje, zatvori ovaj prozor ili pritisni Ctrl+C
echo.
echo ════════════════════════════════════════════════════════════
echo.

cd univerzitet-frontend
python -m http.server 5500

pause
