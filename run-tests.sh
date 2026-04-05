#!/bin/bash
echo "================================================"
echo " Iniciando execucao dos testes - Dog API"
echo "================================================"

mvn test

echo ""
echo "================================================"
echo " Testes concluidos! Gerando relatorio Allure..."
echo "================================================"

mvn allure:serve