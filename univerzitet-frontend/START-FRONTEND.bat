@echo off
chcp 65001 >nul
cd /d "%~dp0"

echo ============================================================
echo   AURELIA UNIVERSITY - Academic Information System
echo   Starting the frontend on http://localhost:5500
echo ============================================================
echo.

where python >nul 2>&1
if errorlevel 1 (
    echo Python was not found on this computer.
    echo.
    echo Install Python 3 from https://www.python.org/downloads/
    echo and tick "Add Python to PATH" during installation.
    echo.
    echo Alternatively open this folder in VS Code and use Live Server.
    pause
    exit /b 1
)

echo The backend must already be running on http://localhost:8080
echo Press CTRL+C in this window to stop the server.
echo.

start "" http://localhost:5500
python -m http.server 5500

pause
