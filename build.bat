@echo off
chcp 65001 >nul
cd /d "%~dp0"
echo ========================================
echo   Plintus Visuals - сборка для Minecraft 1.21.11
echo ========================================
where gradle >nul 2>nul
if errorlevel 1 (
  echo ОШИБКА: Gradle не найден.
  echo Установи Gradle 8.14 или новее и Java 21, затем запусти этот файл снова.
  echo.
  pause
  exit /b 1
)
call gradle clean build
if errorlevel 1 (
  echo.
  echo Сборка завершилась с ошибкой. Скопируй сюда весь текст ошибки.
  pause
  exit /b 1
)
echo.
echo ГОТОВО! Файл мода находится в папке:
echo build\libs\
explorer "%~dp0build\libs"
pause
