@echo off
chcp 65001 >nul
title Backend Spring Boot - Apaño
color 0A

echo.
echo ╔══════════════════════════════════════════════════════════╗
echo ║     BACKEND SPRING BOOT - APAÑO                          ║
echo ║     Servidor iniciando en http://localhost:8080         ║
echo ╚══════════════════════════════════════════════════════════╝
echo.
echo ⚠️  IMPORTANTE: NO CIERRES ESTA VENTANA
echo    El servidor debe seguir corriendo para funcionar
echo.
echo ⚠️  Para detener el servidor, presiona Ctrl+C
echo.
echo ════════════════════════════════════════════════════════════
echo.

REM Cambiar al directorio del script
cd /d "%~dp0"

REM Verificar Java
java -version >nul 2>&1
if %ERRORLEVEL% NEQ 0 (
    echo ❌ ERROR: Java no está instalado
    echo.
    echo Por favor instala Java 17 o superior desde:
    echo https://adoptium.net/
    echo.
    pause
    exit /b 1
)

REM Verificar y descargar gradle-wrapper.jar si falta
if not exist "gradle\wrapper\gradle-wrapper.jar" (
    echo ⚠️  Descargando gradle-wrapper.jar...
    if not exist "gradle\wrapper" mkdir "gradle\wrapper"
    powershell -Command "try { Invoke-WebRequest -Uri 'https://raw.githubusercontent.com/gradle/gradle/v8.5.0/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar' -ErrorAction Stop } catch { Write-Host 'Error al descargar'; exit 1 }" >nul 2>&1
)

REM Ejecutar backend
echo Iniciando servidor...
echo.
gradlew.bat bootRun

REM Si llega aquí, el servidor se detuvo
echo.
echo ════════════════════════════════════════════════════════════
echo El servidor se ha detenido
echo ════════════════════════════════════════════════════════════
pause




