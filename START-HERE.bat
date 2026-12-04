@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ============================================================
echo   AURELIA UNIVERSITY - Academic Information System
echo ============================================================
echo.
echo 1) BACKEND
echo    - Double-click: univerzitet-backend\START-APP.bat
echo    - Or open the folder in IntelliJ IDEA and run
echo      UniverzitetApplication.java
echo    - Backend: http://localhost:8080
echo.
echo 2) FRONTEND
echo    - Double-click: univerzitet-frontend\START-FRONTEND.bat
echo    - Or open univerzitet-frontend\index.html with Live Server
echo    - Frontend: http://localhost:5500
echo.
echo 3) TESTS
echo    cd univerzitet-backend
echo    mvnw.cmd test
echo.
echo ============================================================
echo   WHAT YOU NEED
echo ============================================================
echo   Java 17 or newer   https://adoptium.net/temurin/releases/
echo   Python 3 (optional) https://www.python.org/downloads/
echo   No Maven install needed - the Maven wrapper is included.
echo.
echo Full guide: RUNNING-THE-APP.md
echo.
pause
