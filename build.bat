@echo off
where gradle >nul 2>nul
if errorlevel 1 (
  echo Nie znaleziono Gradle. Otworz folder projektu w IntelliJ IDEA albo zainstaluj Gradle 8.11.1.
  pause
  exit /b 1
)
gradle build
if errorlevel 1 exit /b 1
echo.
echo Gotowy plik: build\libs\signswapfix-1.0.0.jar
pause
