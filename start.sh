#!/bin/bash

# Script de inicialização do Plano Saúde API
# Autor: Lucas Reis

echo "╔══════════════════════════════════════════════════════════════════════════╗"
echo "║                    PLANO SAÚDE API - INICIANDO                           ║"
echo "╚══════════════════════════════════════════════════════════════════════════╝"
echo ""

# Verificar se Java está instalado
if ! command -v java &> /dev/null; then
    echo "❌ Java não encontrado. Por favor, instale Java 17 ou superior."
    exit 1
fi

# Verificar versão do Java
JAVA_VERSION=$(java -version 2>&1 | head -n 1 | cut -d'"' -f2 | cut -d'.' -f1)
if [ "$JAVA_VERSION" -lt 17 ]; then
    echo "❌ Java 17 ou superior é necessário. Versão encontrada: $JAVA_VERSION"
    exit 1
fi

echo "✅ Java instalado: $(java -version 2>&1 | head -n 1)"
echo ""

# Escolher modo de execução
echo "Selecione o modo de execução:"
echo "1) Desenvolvimento (H2 em memória)"
echo "2) Produção (PostgreSQL - requer configuração)"
echo "3) Docker Compose (PostgreSQL em container)"
echo ""
read -p "Escolha uma opção (1-3): " option

case $option in
    1)
        echo ""
        echo "🚀 Iniciando em modo DESENVOLVIMENTO..."
        echo "   • Banco de dados: H2 (em memória)"
        echo "   • Profile: dev"
        echo ""
        ./gradlew bootRun
        ;;
    2)
        echo ""
        echo "🚀 Iniciando em modo PRODUÇÃO..."
        echo "   • Banco de dados: PostgreSQL"
        echo "   • Profile: prod"
        echo ""
        echo "⚠️  Certifique-se de que as variáveis de ambiente estão configuradas:"
        echo "   - DATABASE_URL"
        echo "   - DATABASE_USERNAME"
        echo "   - DATABASE_PASSWORD"
        echo ""
        read -p "Pressione ENTER para continuar ou CTRL+C para cancelar..."
        ./gradlew bootRun --args='--spring.profiles.active=prod'
        ;;
    3)
        echo ""
        echo "🐳 Iniciando com Docker Compose..."
        echo "   • PostgreSQL em container"
        echo "   • Aplicação em container"
        echo ""
        if ! command -v docker-compose &> /dev/null && ! command -v docker &> /dev/null; then
            echo "❌ Docker ou Docker Compose não encontrado."
            exit 1
        fi
        
        # Verificar se docker compose está disponível
        if docker compose version &> /dev/null; then
            docker compose up -d
            echo ""
            echo "✅ Containers iniciados!"
            echo ""
            echo "📊 Ver logs:"
            echo "   docker compose logs -f app"
            echo ""
            echo "🛑 Para parar:"
            echo "   docker compose down"
        else
            docker-compose up -d
            echo ""
            echo "✅ Containers iniciados!"
            echo ""
            echo "📊 Ver logs:"
            echo "   docker-compose logs -f app"
            echo ""
            echo "🛑 Para parar:"
            echo "   docker-compose down"
        fi
        ;;
    *)
        echo "❌ Opção inválida"
        exit 1
        ;;
esac

echo ""
echo "╔══════════════════════════════════════════════════════════════════════════╗"
echo "║                           ACESSE A API                                   ║"
echo "╠══════════════════════════════════════════════════════════════════════════╣"
echo "║  API:     http://localhost:8080/api                                      ║"
echo "║  Swagger: http://localhost:8080/api/swagger-ui.html                      ║"
echo "║  H2:      http://localhost:8080/api/h2-console (apenas modo dev)         ║"
echo "╚══════════════════════════════════════════════════════════════════════════╝"

