#!/bin/bash
echo ""
echo " ============================================"
echo "   SISTEMA DE GESTAO DE PECUARIA v1.0"
echo "   Projeto Integrador - Centro META 2026"
echo " ============================================"
echo ""

if ! command -v java &> /dev/null; then
    echo " [ERRO] Java nao encontrado!"
    echo " Ubuntu/Debian: sudo apt install openjdk-17-jdk"
    echo " macOS: brew install openjdk@17"
    exit 1
fi

if ! command -v mvn &> /dev/null; then
    echo " [ERRO] Maven nao encontrado!"
    echo " Ubuntu/Debian: sudo apt install maven"
    echo " macOS: brew install maven"
    exit 1
fi

echo " [OK] Java e Maven encontrados!"
echo ""
echo " Iniciando... Quando aparecer 'Started PecuariaApplication'"
echo " abra: http://localhost:8080"
echo ""

mvn spring-boot:run
