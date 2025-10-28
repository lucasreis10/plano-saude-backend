# Guia de Início Rápido - Plano Saúde API

## 🚀 Start em 5 minutos

### Opção 1: Desenvolvimento Local (H2 em Memória)

1. **Clone e entre no diretório**:
```bash
cd /Users/lucasreis/Development/plano-saude
```

2. **Execute a aplicação**:
```bash
./gradlew bootRun
```

3. **Acesse**:
- API: http://localhost:8080/api
- Swagger: http://localhost:8080/api/swagger-ui.html
- H2 Console: http://localhost:8080/api/h2-console
  - URL: `jdbc:h2:mem:planosaude`
  - Username: `sa`
  - Password: (deixe em branco)

### Opção 2: Docker Compose (PostgreSQL)

1. **Inicie os containers**:
```bash
docker-compose up -d
```

2. **Acompanhe os logs**:
```bash
docker-compose logs -f app
```

3. **Acesse**:
- API: http://localhost:8080/api
- Swagger: http://localhost:8080/api/swagger-ui.html

4. **Pare os containers**:
```bash
docker-compose down
```

### Opção 3: Produção com PostgreSQL Local

1. **Configure as variáveis de ambiente**:
```bash
export DATABASE_URL=jdbc:postgresql://localhost:5432/planosaude
export DATABASE_USERNAME=postgres
export DATABASE_PASSWORD=sua_senha
```

2. **Execute com profile de produção**:
```bash
./gradlew bootRun --args='--spring.profiles.active=prod'
```

## 📝 Primeiro Teste

### Criar um Cliente

```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Maria Santos",
    "cpf": "98765432100",
    "email": "maria@email.com",
    "telefone": "11988887777",
    "dataNascimento": "1985-05-20",
    "cidade": "Rio de Janeiro",
    "estado": "RJ",
    "observacoes": "Interessada em plano individual"
  }'
```

### Listar Clientes

```bash
curl http://localhost:8080/api/clientes
```

## 🧪 Executar Testes

```bash
./gradlew test
```

## 📊 Ver Relatório de Testes

```bash
open build/reports/tests/test/index.html
```

## 🏗️ Build do Projeto

```bash
./gradlew clean build
```

O JAR será gerado em: `build/libs/plano-saude-0.0.1-SNAPSHOT.jar`

## 🐳 Build da Imagem Docker

```bash
docker build -t plano-saude:latest .
```

## 📚 Documentação Adicional

- [README.md](README.md) - Documentação completa
- [ESTRUTURA.md](ESTRUTURA.md) - Arquitetura do projeto
- [API_EXAMPLES.md](API_EXAMPLES.md) - Exemplos de uso da API

## ❓ Problemas Comuns

### Porta 8080 já está em uso

Altere a porta no `application.properties`:
```properties
server.port=8081
```

### Erro de Java Version

O projeto requer Java 17 ou superior. Verifique sua versão:
```bash
java -version
```

### Erro no Banco de Dados

Se estiver usando PostgreSQL, verifique se o banco está rodando:
```bash
docker ps | grep postgres
```

## 🔥 Hot Reload (DevTools)

O projeto já vem com Spring DevTools configurado. Basta fazer alterações no código e o Gradle irá recompilar automaticamente.

Para ativar no IntelliJ IDEA:
1. Settings → Build, Execution, Deployment → Compiler
2. Marque "Build project automatically"
3. Settings → Advanced Settings
4. Marque "Allow auto-make to start even if developed application is currently running"

## 📈 Próximos Passos

1. Explore a API usando Swagger UI
2. Leia a documentação completa no [README.md](README.md)
3. Entenda a arquitetura em [ESTRUTURA.md](ESTRUTURA.md)
4. Veja mais exemplos em [API_EXAMPLES.md](API_EXAMPLES.md)
5. Adicione suas próprias entidades e endpoints

## 🎯 Recursos Implementados

- ✅ CRUD completo de Clientes
- ✅ Validação de dados
- ✅ Tratamento de exceções
- ✅ Documentação Swagger
- ✅ Suporte a H2 e PostgreSQL
- ✅ Liquibase para migrations
- ✅ Testes unitários
- ✅ Docker e Docker Compose
- ✅ Arquitetura em camadas

Bom desenvolvimento! 🚀

