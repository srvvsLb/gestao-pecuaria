@echo off
chcp 65001 > nul
title Gestao Pecuaria

echo.
echo  ============================================
echo    SISTEMA DE GESTAO DE PECUARIA v1.0
echo    Projeto Integrador - Centro META 2026
echo  ============================================
echo.

REM Verifica Java
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo  [ERRO] Java nao encontrado!
    echo.
    echo  Instale o Java 17 em:
    echo  https://adoptium.net/temurin/releases/?version=17
    echo.
    pause
    exit /b 1
)

REM Verifica Maven
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo  [ERRO] Maven nao encontrado!
    echo.
    echo  Instale o Maven em:
    echo  https://maven.apache.org/download.cgi
    echo  e adicione ao PATH do sistema.
    echo.
    pause
    exit /b 1
)

echo  [OK] Java e Maven encontrados!
echo.
echo  Iniciando o sistema... (aguarde)
echo  Na primeira vez pode demorar alguns minutos
echo  para baixar as dependencias.
echo.
echo  Quando aparecer "Started PecuariaApplication"
echo  abra o navegador em: http://localhost:8080
echo.

mvn spring-boot:run

pause
