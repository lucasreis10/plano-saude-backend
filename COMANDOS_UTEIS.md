# Comandos Úteis - Plano Saúde

## 🚀 Execução

### Iniciar Aplicação
```bash
# Modo desenvolvimento (H2)
./gradlew bootRun

# Modo produção (PostgreSQL)
./gradlew bootRun --args='--spring.profiles.active=prod'

# Com debug remoto (porta 5005)
./gradlew bootRun --debug-jvm
```

### Executar JAR
```bash
# Gerar JAR
./gradlew clean build

# Executar JAR
java -jar build/libs/plano-saude-0.0.1-SNAPSHOT.jar

# Executar com profile específico
java -jar build/libs/plano-saude-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## 🧪 Testes

### Executar Todos os Testes
```bash
./gradlew test
```

### Executar Teste Específico
```bash
./gradlew test --tests ClienteServiceTest
./gradlew test --tests "ClienteServiceTest.deveCriarClienteComSucesso"
```

### Ver Relatório de Testes
```bash
open build/reports/tests/test/index.html
```

### Executar com Cobertura (JaCoCo)
```bash
# Adicione ao build.gradle primeiro:
# plugins { id 'jacoco' }
./gradlew test jacocoTestReport
open build/reports/jacoco/test/html/index.html
```

## 🏗️ Build

### Limpar Build
```bash
./gradlew clean
```

### Build Completo
```bash
./gradlew clean build
```

### Build sem Testes
```bash
./gradlew clean build -x test
```

### Verificar Dependências
```bash
./gradlew dependencies
```

### Atualizar Dependências
```bash
./gradlew dependencyUpdates
```

## 🐳 Docker

### Build da Imagem
```bash
docker build -t plano-saude:latest .
```

### Executar Container
```bash
docker run -p 8080:8080 plano-saude:latest
```

### Docker Compose
```bash
# Iniciar
docker-compose up -d

# Ver logs
docker-compose logs -f
docker-compose logs -f app

# Parar
docker-compose down

# Parar e remover volumes
docker-compose down -v

# Rebuild
docker-compose up -d --build
```

## 🗄️ Banco de Dados

### PostgreSQL Local

#### Iniciar PostgreSQL (Docker)
```bash
docker run --name postgres-plano-saude \
  -e POSTGRES_DB=planosaude \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -p 5432:5432 \
  -d postgres:15-alpine
```

#### Conectar ao PostgreSQL
```bash
docker exec -it postgres-plano-saude psql -U postgres -d planosaude
```

#### Comandos PostgreSQL úteis
```sql
-- Listar tabelas
\dt

-- Descrever tabela
\d clientes

-- Ver dados
SELECT * FROM clientes;

-- Ver logs do Liquibase
SELECT * FROM databasechangelog;

-- Sair
\q
```

### H2 Console

Acesse: http://localhost:8080/api/h2-console

**Configurações**:
- JDBC URL: `jdbc:h2:mem:planosaude`
- Username: `sa`
- Password: (vazio)

## 📝 Liquibase

### Criar Nova Migration
```bash
# 1. Crie o arquivo XML em src/main/resources/db/changelog/changes/
# 2. Adicione no db.changelog-master.xml
```

### Executar Migrations Manualmente
```bash
./gradlew update
```

### Ver Status das Migrations
```bash
./gradlew status
```

### Rollback (se configurado)
```bash
./gradlew rollback -PliquibaseCommandValue=1
```

## 🔍 Logs

### Ver Logs da Aplicação
```bash
tail -f logs/application.log
```

### Ajustar Nível de Log
Edite `application.properties`:
```properties
logging.level.root=INFO
logging.level.com.lucasreis.planosaude=DEBUG
logging.level.org.springframework.web=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

## 📊 Monitoramento

### Actuator (Adicione a dependência primeiro)
```gradle
implementation 'org.springframework.boot:spring-boot-starter-actuator'
```

Endpoints úteis:
- http://localhost:8080/api/actuator/health
- http://localhost:8080/api/actuator/info
- http://localhost:8080/api/actuator/metrics

## 🧹 Limpeza

### Limpar Cache do Gradle
```bash
./gradlew clean --refresh-dependencies
```

### Remover Diretório Build
```bash
rm -rf build/
```

### Remover Cache Local do Gradle
```bash
rm -rf .gradle/
```

## 🔧 Gradle Wrapper

### Atualizar Gradle
```bash
./gradlew wrapper --gradle-version 8.5
```

## 📚 Documentação

### Gerar Documentação JavaDoc
```bash
./gradlew javadoc
open build/docs/javadoc/index.html
```

## 🌐 API

### Testar Endpoints com cURL

#### Criar Cliente
```bash
curl -X POST http://localhost:8080/api/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Teste",
    "cpf": "12345678901",
    "email": "teste@email.com",
    "telefone": "11999999999",
    "dataNascimento": "1990-01-01",
    "cidade": "São Paulo",
    "estado": "SP"
  }'
```

#### Listar Clientes
```bash
curl http://localhost:8080/api/clientes
```

#### Buscar por ID
```bash
curl http://localhost:8080/api/clientes/1
```

### Testar com HTTPie (mais legível)
```bash
# Instalar: brew install httpie

# GET
http :8080/api/clientes

# POST
http POST :8080/api/clientes \
  nome="Teste" \
  cpf="12345678901" \
  email="teste@email.com" \
  telefone="11999999999" \
  dataNascimento="1990-01-01" \
  cidade="São Paulo" \
  estado="SP"
```

## 🔒 Segurança (Para implementação futura)

### Gerar Secret Key para JWT
```bash
openssl rand -base64 64
```

### Hash de Senha
```java
BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String hashedPassword = encoder.encode("senha123");
```

## 📦 Deploy

### Gerar JAR Executável
```bash
./gradlew bootJar
```

O JAR estará em: `build/libs/plano-saude-0.0.1-SNAPSHOT.jar`

### Deploy em Servidor
```bash
# Copiar JAR
scp build/libs/plano-saude-0.0.1-SNAPSHOT.jar user@server:/path/

# Executar no servidor
nohup java -jar plano-saude-0.0.1-SNAPSHOT.jar > application.log 2>&1 &
```

## 🎯 Produtividade

### Assistir Mudanças e Recompilar (DevTools)
O Spring DevTools já está configurado. Apenas faça alterações e salve.

### Debug no IntelliJ IDEA
1. Clique com botão direito em `PlanoSaudeApplication.java`
2. Selecione "Debug 'PlanoSaudeApplication'"
3. Ou use a configuração Run/Debug

### Profiles no IntelliJ IDEA
1. Edit Configurations
2. Add VM Options: `-Dspring.profiles.active=dev`

## 📈 Performance

### Analisar Tempo de Build
```bash
./gradlew build --profile
open build/reports/profile/profile-*.html
```

### Executar com JVM Options
```bash
java -Xms512m -Xmx1024m -jar build/libs/plano-saude-0.0.1-SNAPSHOT.jar
```

## 🆘 Troubleshooting

### Porta 8080 em Uso
```bash
# Descobrir processo
lsof -i :8080

# Matar processo
kill -9 <PID>
```

### Limpar Tudo e Recomeçar
```bash
./gradlew clean
rm -rf .gradle build/
./gradlew build
```

### Verificar Java Version
```bash
java -version
./gradlew -version
```

---

**Dica**: Adicione alias úteis no seu `.zshrc` ou `.bashrc`:

```bash
alias psbuild='cd /Users/lucasreis/Development/plano-saude && ./gradlew clean build'
alias psrun='cd /Users/lucasreis/Development/plano-saude && ./gradlew bootRun'
alias pstest='cd /Users/lucasreis/Development/plano-saude && ./gradlew test'
alias pslogs='cd /Users/lucasreis/Development/plano-saude && tail -f logs/application.log'
```

