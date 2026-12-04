@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ============================================================
echo   AURELIA UNIVERSITY - Academic Information System
echo   Starting the backend on http://localhost:8080
echo ============================================================
echo.

java -version >nul 2>&1
if errorlevel 1 (
    echo Java was not found on this computer.
    echo.
    echo Install Java 17 or newer from https://adoptium.net/temurin/releases/
    echo and add it to PATH, then run this script again.
    pause
    exit /b 1
)

echo Java found. Starting Spring Boot with the Maven wrapper...
echo The first run downloads dependencies and can take a few minutes.
echo.
echo H2 console:    http://localhost:8080/h2-console
echo REST API:      http://localhost:8080/api/studenti
echo.
echo Press CTRL+C in this window to stop the server.
echo.

call mvnw.cmd spring-boot:run

pause
